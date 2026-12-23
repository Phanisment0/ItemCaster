plugins {
	id("java-library")
	alias(libs.plugins.paperweight.userdev)
	alias(libs.plugins.shadow)
	alias(libs.plugins.run.paper)
}

group = providers.gradleProperty("group").get()
version = providers.gradleProperty("version").get()

base {
	archivesName.set(providers.gradleProperty("archivesName"))
}

repositories {
	mavenCentral()

	maven("https://hub.spigotmc.org/nexus/content/groups/public/")
	maven("https://repo.papermc.io/repository/maven-public/")
	maven("https://mvn.lumine.io/repository/maven-public/")
	maven("https://repo.extendedclip.com/releases/")
	maven("https://repo.momirealms.net/releases/")
	maven("https://repo.oraxen.com/releases")
	maven("https://repo.nexomc.com/releases")
	maven("https://maven.devs.beer/")
}

val mockitoAgent = configurations.create("mockitoAgent")

dependencies {
	// Test Unit
	testImplementation(libs.junit.api)
	testRuntimeOnly(libs.junit.engine)
	testRuntimeOnly(libs.junit.launcher)

	// Mockito
	testImplementation(libs.mockito.core)
	mockitoAgent(libs.mockito.core) {
		isTransitive = false
	}

	// Core API
	paperweight.paperDevBundle(libs.versions.paper.api.get())

	compileOnly(libs.mythicmobs)
	testRuntimeOnly(libs.mythicmobs)

	// Bundled Libraries
	implementation(libs.bstats.bukkit)

	// Optional Plugin APIs
	compileOnly(libs.placeholderapi)

	// Plugin Compatibility
	compileOnly(libs.itemsadder)
	compileOnly(libs.oraxen)
	compileOnly(libs.nexo)
	compileOnly(libs.craftengine.core)
	compileOnly(libs.craftengine.bukkit)
	compileOnly(libs.auraskills)
}

tasks.processResources {
	val properties = mapOf(
		"version" to project.version,
		"description" to project.description
	)

	inputs.properties(properties)

	filesMatching("plugin.yml") {
		expand(properties)
	}
}

tasks.shadowJar {
	archiveClassifier.set("")

	relocate(
		"org.bstats",
		"io.phanisment.itemcaster.lib.bstats"
	)

	from("LICENSE") {
		into("/")
	}
}

tasks.build {
	dependsOn(tasks.shadowJar)
}

java {
	toolchain {
		languageVersion.set(JavaLanguageVersion.of(25))
	}
}

tasks.runServer {
	minecraftVersion(libs.versions.minecraft.get())

	jvmArgs(
		"-Xms2G",
		"-Xmx2G",
		"-Dcom.mojang.eula.agree=true"
	)
}

tasks.test {
	useJUnitPlatform()
	jvmArgs("-javaagent:${mockitoAgent.asPath}")
	testLogging {
		events("passed", "skipped", "failed")
	}
}
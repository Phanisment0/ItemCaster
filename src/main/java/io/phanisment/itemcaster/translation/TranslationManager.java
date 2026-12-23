package io.phanisment.itemcaster.translation;

import java.io.File;
import org.bukkit.configuration.file.YamlConfiguration;
import io.phanisment.itemcaster.Storage;
import io.phanisment.itemcaster.util.CasterLogger;

import static io.phanisment.itemcaster.ItemCaster.inst;

public final class TranslationManager {
	public static Translation load() {
		var folder = new File(inst().getDataFolder(), "lang");
		if (!folder.exists()) folder.mkdir();
		var locale = Storage.lang + ".yml";
		saveLang(locale);
		var file = new File(folder, locale);
		if (!file.exists()) {
			CasterLogger.log("Language " + Storage.lang + " not found! Using en_us.");
			locale = "en_us.yml";
			saveLang(locale);
			file = new File(folder, locale);
		}
		return new Translation(YamlConfiguration.loadConfiguration(file));
	}

	private static void saveLang(String locale) {
		var loc = "lang/" + locale;
		var file = new File(inst().getDataFolder(), loc);
		if (!file.exists() && inst().getResource(loc) != null) inst().saveResource(loc, false);
	}
}

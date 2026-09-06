package io.phanisment.itemcaster.translation;

import java.text.MessageFormat;

import org.bukkit.configuration.ConfigurationSection;

public class Translation {
	private final ConfigurationSection config;
	
	public Translation(ConfigurationSection config) {
		this.config = config;
	}

	public String get(String path) {
		return config.getString(path, path);
	}

	public String get(String path, Object... args) {
		return MessageFormat.format(config.getString(path, path), args);
	}
}

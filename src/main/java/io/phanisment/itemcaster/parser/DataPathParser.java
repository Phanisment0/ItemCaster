package io.phanisment.itemcaster.parser;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import io.phanisment.itemcaster.skill.SkillAttribute;

public final class DataPathParser {
	private static final char SEPARATOR = '.';
	private static final Map<String, String[]> PATH_CACHE = new ConcurrentHashMap<>();

	private DataPathParser() {}

	@SuppressWarnings("unchecked")
	public static <T> T parse(Object source, String path) {
		if (source == null || path == null || path.isEmpty()) return null;

		Object current = source;
		for (String token : PATH_CACHE.computeIfAbsent(path, DataPathParser::split)) {
			current = switch (current) {
				case Map<?, ?> map -> map.get(token);
				case List<?> list -> getFromList(list, token);
				case SkillAttribute attribute -> attribute.getAsMap().get(token);
				default -> null;
			};
			if (current == null) return null;
		}
		return (T) current;
	}

	private static String[] split(String path) {
		List<String> tokens = new ArrayList<>();
		int start = 0;
		int end;
		while ((end = path.indexOf(SEPARATOR, start)) != -1) {
			tokens.add(path.substring(start, end));
			start = end + 1;
		}
		tokens.add(path.substring(start));
		return tokens.toArray(String[]::new);
	}

	private static Object getFromList(List<?> list, String token) {
		if (token.isEmpty()) return null;

		int index = 0;
		for (int i = 0; i < token.length(); i++) {
			char c = token.charAt(i);
			if (c < '0' || c > '9') return null;
			index = index * 10 + (c - '0');
			if (index >= list.size()) return null; // prevents int overflow
		}
		return list.get(index);
	}
}
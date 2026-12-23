package io.phanisment.itemcaster.util;

import java.util.Objects;

/**
 * Based on Fabric Yarn's <a href="https://maven.fabricmc.net/docs/yarn-1.21.1+build.3/net/minecraft/util/Identifier.html">Identifier</a>,
 * with some changes to make it more flexible.
 */
public final class Identifier implements Comparable<Identifier> {
	private static final char NAMESPACE_SEPARATOR = ':';
	private static final String DEFAULT_NAMESPACE = "minecraft";

	private final String namespace;
	private final String path;

	/**
	 * Parses "namespace:path" or "path".
	 *
	 * @throws IllegalIdentifierException if text is invalid
	 */
	public Identifier(String text) throws IllegalIdentifierException {
		this(split(text));
	}

	private Identifier(String[] parts) throws IllegalIdentifierException {
		this(parts[0], parts[1]);
	}

	public Identifier(String namespace, String path) throws IllegalIdentifierException {
		if (namespace == null || namespace.isEmpty()) namespace = DEFAULT_NAMESPACE;
		if (!isValid(namespace, false)) throw new IllegalIdentifierException("Invalid namespace: " + namespace);
		if (!isValid(path, true)) throw new IllegalIdentifierException("Invalid path: " + path);

		this.namespace = namespace;
		this.path = path;
	}

	public Identifier(Identifier other) {
		this.namespace = other.namespace;
		this.path = other.path;
	}

	private static String[] split(String text) throws IllegalIdentifierException {
		if (text == null || text.isEmpty()) throw new IllegalIdentifierException("Identifier cannot be empty");

		int index = text.indexOf(NAMESPACE_SEPARATOR);
		if (index == -1) return new String[] { DEFAULT_NAMESPACE, text };
		return new String[] { text.substring(0, index), text.substring(index + 1) };
	}

	public static Identifier of(String text) {
		try {
			return new Identifier(text);
		} catch (IllegalIdentifierException e) {
			CasterLogger.log(e.getMessage());
			return null;
		}
	}

	public static Identifier of(String namespace, String path) {
		try {
			return new Identifier(namespace, path);
		} catch (IllegalIdentifierException e) {
			CasterLogger.log(e.getMessage());
			return null;
		}
	}

	/** Identifier is immutable, so no copy is needed. */
	public static Identifier of(Identifier identifier) {
		return identifier;
	}

	public String namespace() {
		return namespace;
	}

	public String path() {
		return path;
	}

	private static boolean isValid(String text, boolean isPath) {
		if (text == null || text.isEmpty()) return false;
		for (int i = 0; i < text.length(); i++) {
			char c = text.charAt(i);
			boolean common = (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9') || c == '_' || c == '-' || c == '.';
			if (!common && !(isPath && (c == '/' || c == NAMESPACE_SEPARATOR))) return false;
		}
		return true;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof Identifier other)) return false;
		return namespace.equals(other.namespace) && path.equals(other.path);
	}

	@Override
	public int hashCode() {
		return Objects.hash(namespace, path);
	}

	@Override
	public int compareTo(Identifier other) {
		int result = namespace.compareTo(other.namespace);
		return result != 0 ? result : path.compareTo(other.path);
	}

	@Override
	public String toString() {
		return namespace + NAMESPACE_SEPARATOR + path;
	}
}
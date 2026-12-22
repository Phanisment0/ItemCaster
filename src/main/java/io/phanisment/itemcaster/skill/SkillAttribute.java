package io.phanisment.itemcaster.skill;

import io.lumine.mythic.core.utils.jnbt.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import static io.phanisment.itemcaster.ItemCaster.core;

public class SkillAttribute {
	private final Map<String, Object> data;

	public SkillAttribute() {
		this.data = new HashMap<>();
	}

	public SkillAttribute(Map<String, Object> data) {
		this.data = new HashMap<>(data);
	}

	public SkillAttribute(CompoundTag tag) {
		this.data = fromTagMap(tag.getValue());
	}

	public static SkillAttribute of(Map<String, Tag> tags) {
		return new SkillAttribute(fromTagMap(tags));
	}

	public static SkillAttribute empty() {
		return new SkillAttribute().skill("empty").activator("empty");
	}

	public String skill() {
		return get(AttributeKeys.SKILL, String.class, null);
	}

	public SkillAttribute skill(String value) {
		return set(AttributeKeys.SKILL, String.class, value);
	}

	public String activator() {
		return get(AttributeKeys.ACTIVATOR, String.class, null);
	}

	public SkillAttribute activator(String value) {
		return set(AttributeKeys.ACTIVATOR, String.class, value);
	}

	@SuppressWarnings("unchecked")
	public Map<String, Object> variable() {
		Object value = data.get(AttributeKeys.VARIABLES.key);
		if (value instanceof Map<?, ?> map) return (Map<String, Object>) map;

		Map<String, Object> created = new HashMap<>();
		data.put(AttributeKeys.VARIABLES.key, created);
		return created;
	}

	public SkillAttribute variable(Map<String, Object> value) {
		return set(AttributeKeys.VARIABLES, Map.class, value);
	}

	public SkillAttribute variable(String key, Object value) {
		variable().put(key, value);
		return this;
	}

	public <T> SkillAttribute set(AttributeKeys key, Class<T> type, T value) {
		if (value == null) data.remove(key.key);
		else data.put(key.key, value);
		return this;
	}

	public void unset(AttributeKeys key) {
		data.remove(key.key);
	}

	public <T> T get(AttributeKeys key, Class<T> type, T def) {
		Object value = data.get(key.key);
		if (type.isInstance(value)) return type.cast(value);
		if (value instanceof Number n) {
			if (type == Boolean.class) return type.cast(n.intValue() != 0);
			if (type == Byte.class) return type.cast(n.byteValue());
			if (type == Integer.class) return type.cast(n.intValue());
			if (type == Float.class) return type.cast(n.floatValue());
			if (type == Double.class) return type.cast(n.doubleValue());
		}
		return def;
	}

	public boolean has(AttributeKeys key) {
		return data.containsKey(key.key);
	}

	public Map<String, Object> getAsMap() {
		return data;
	}

	public Map<String, Tag> getAsTagMap() {
		return toTagMap(data);
	}

	public CompoundTag getAsCompound() {
		return toCompound(data);
	}

	@Override
	public String toString() {
		return data.toString();
	}

	private static CompoundTag toCompound(Map<?, ?> map) {
		return core().getVolatileCodeHandler().createCompoundTag(toTagMap(map));
	}

	private static Map<String, Tag> toTagMap(Map<?, ?> map) {
		Map<String, Tag> tags = new HashMap<>();
		for (var entry : map.entrySet()) {
			Tag tag = toTag(entry.getValue());
			if (tag != null) tags.put(String.valueOf(entry.getKey()), tag);
		}
		return tags;
	}

	private static Tag toTag(Object value) {
		if (value instanceof String s) return new StringTag(s);
		if (value instanceof Boolean b) return new ByteTag((byte) (b ? 1 : 0));
		if (value instanceof Byte b) return new ByteTag(b);
		if (value instanceof Short s) return new ShortTag(s);
		if (value instanceof Integer i) return new IntTag(i);
		if (value instanceof Long l) return new LongTag(l);
		if (value instanceof Float f) return new FloatTag(f);
		if (value instanceof Double d) return new DoubleTag(d);
		if (value instanceof Map<?, ?> map) return toCompound(map);
		if (value instanceof List<?> list) return toListTag(list);
		return null;
	}

	private static ListTag toListTag(List<?> list) {
		List<Tag> tags = new ArrayList<>(list.size());
		Class<? extends Tag> type = null;
		for (Object element : list) {
			Tag tag = toTag(element);
			if (tag == null) continue;
			if (type == null) type = tag.getClass();
			else if (type != tag.getClass()) throw new IllegalArgumentException("NBT list must contain one tag type, found " + type.getSimpleName() + " and " + tag.getClass().getSimpleName());
			tags.add(tag);
		}
		return new ListTag(type != null ? type : StringTag.class, tags);
	}

	private static Object fromTag(Tag tag) {
		if (tag instanceof CompoundTag compound) return fromTagMap(compound.getValue());
		if (tag instanceof ListTag list) {
			List<Object> result = new ArrayList<>();
			for (Tag element : list.getValue()) {
				Object value = fromTag(element);
				if (value != null) result.add(value);
			}
			return result;
		}
		return tag.getValue();
	}

	private static Map<String, Object> fromTagMap(Map<String, Tag> tags) {
		Map<String, Object> result = new HashMap<>();
		for (var entry : tags.entrySet()) {
			Object value = fromTag(entry.getValue());
			if (value != null) result.put(entry.getKey(), value);
		}
		return result;
	}

	public enum AttributeKeys {
		SKILL, ACTIVATOR, POWER, COOLDOWN, SNEAKING, SIGNAL, VARIABLES, CANCEL_EVENT, SHOW_COOLDOWN;

		private final String key = name().toLowerCase(Locale.ROOT);

		@Override
		public String toString() {
			return key;
		}
	}
}

package io.phanisment.itemcaster.parser;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

import io.phanisment.itemcaster.skill.SkillAttribute;

class DataPathParserTest {

	// Map Parsing
	@Test
	void shouldParseSimpleMapValue() {
		Map<String, Object> source = Map.of("name", "Sword");
		String result = DataPathParser.parse(source, "name");
		assertEquals("Sword", result);
	}

	@Test
	void shouldParseNestedMapValue() {
		Map<String, Object> source = Map.of(
				"item", Map.of(
						"weapon", Map.of(
								"name", "Iron Sword"
						)
				)
		);

		String result = DataPathParser.parse(source, "item.weapon.name");
		assertEquals("Iron Sword", result);
	}

	@Test
	void shouldParseMapWithNumericValue() {
		Map<String, Object> source = Map.of("damage", 25);
		Integer result = DataPathParser.parse(source, "damage");
		assertEquals(25, result);
	}

	@Test
	void shouldReturnNullWhenMapKeyDoesNotExist() {
		Map<String, Object> source = Map.of("name", "Sword");
		assertNull(DataPathParser.parse(source, "damage"));
	}

	@Test
	void shouldReturnNullWhenNestedMapKeyDoesNotExist() {
		Map<String, Object> source = Map.of("item", Map.of("name", "Sword"));
		assertNull(DataPathParser.parse(source, "item.weapon.damage"));
	}

	@Test
	void shouldReturnNullWhenMapValueIsNull() {
		Map<String, Object> source = new HashMap<>();
		source.put("item", null);
		assertNull(DataPathParser.parse(source, "item"));
	}



	// List Parsing
	@Test
	void shouldParseListValueUsingIndex() {
		List<String> source = List.of(
				"Sword",
				"Axe",
				"Bow"
		);

		String result = DataPathParser.parse(source, "1");
		assertEquals("Axe", result);
	}

	@Test
	void shouldParseFirstListElement() {
		List<String> source = List.of(
				"Sword",
				"Axe"
		);

		String result = DataPathParser.parse(source, "0");
		assertEquals("Sword", result);
	}

	@Test
	void shouldParseLastListElement() {
		List<String> source = List.of(
				"Sword",
				"Axe",
				"Bow"
		);

		String result = DataPathParser.parse(source, "2");
		assertEquals("Bow", result);
	}

	@Test
	void shouldSupportLeadingZerosInListIndex() {
		List<String> source = List.of(
				"Sword",
				"Axe"
		);

		String result = DataPathParser.parse(source, "00");
		assertEquals("Sword", result);
	}

	@Test
	void shouldReturnNullWhenListIndexIsOutOfBounds() {
		List<String> source = List.of(
				"Sword",
				"Axe"
		);

		assertNull(DataPathParser.parse(source, "2"));
	}

	@Test
	void shouldReturnNullWhenListIndexIsNegative() {
		List<String> source = List.of(
				"Sword",
				"Axe"
		);

		assertNull(DataPathParser.parse(source, "-1"));
	}

	@Test
	void shouldReturnNullWhenListIndexContainsLetters() {
		List<String> source = List.of(
				"Sword",
				"Axe"
		);

		assertNull(DataPathParser.parse(source, "abc"));
	}

	@Test
	void shouldReturnNullWhenListIndexContainsDecimal() {
		List<String> source = List.of(
				"Sword",
				"Axe"
		);

		assertNull(DataPathParser.parse(source, "1.5"));
	}

	@Test
	void shouldReturnNullWhenListIndexIsEmpty() {
		List<String> source = List.of(
				"Sword",
				"Axe"
		);

		assertNull(DataPathParser.parse(source, ""));
	}

	@Test
	void shouldReturnNullWhenListIsEmpty() {
		List<String> source = List.of();

		assertNull(DataPathParser.parse(source, "0"));
	}

	@Test
	void shouldReturnNullWhenListIndexIsTooLarge() {
		List<String> source = List.of(
				"Sword",
				"Axe"
		);

		assertNull(DataPathParser.parse(source, "999999999999999999999999999999999999999"));
	}



	// Mixed Map & List
	@Test
	void shouldParseMapContainingList() {
		Map<String, Object> source = Map.of(
				"items", List.of(
						"Sword",
						"Axe",
						"Bow"
				)
		);

		String result = DataPathParser.parse(source, "items.1");
		assertEquals("Axe", result);
	}

	@Test
	void shouldParseListContainingMap() {
		Map<String, Object> first = Map.of("name", "Sword");
		Map<String, Object> second = Map.of("name", "Axe");
		List<Map<String, Object>> source = List.of(first, second);
		String result = DataPathParser.parse(source, "1.name");
		assertEquals("Axe", result);
	}

	@Test
	void shouldParseNestedMapAndList() {
		Map<String, Object> source = Map.of(
				"player", Map.of(
						"inventory", List.of(
								Map.of("name", "Sword"),
								Map.of("name", "Axe")
						)
				)
		);

		String result = DataPathParser.parse(source, "player.inventory.1.name");
		assertEquals("Axe", result);
	}

	@Test
	void shouldParseMultipleNestedLists() {
		Map<String, Object> source = Map.of(
				"matrix", List.of(
						List.of(1, 2),
						List.of(3, 4)
				)
		);

		Integer result = DataPathParser.parse(source, "matrix.1.0");
		assertEquals(3, result);
	}

	@Test
	void shouldReturnNullWhenTraversingUnsupportedObject() {
		Map<String, Object> source = Map.of("item", "Sword");
		assertNull(DataPathParser.parse(source, "item.name"));
	}



	// SkillAttribute Parsing
	@Test
	void shouldParseSkillAttributeValue() {
		SkillAttribute source = new SkillAttribute()
				.skill("fireball")
				.activator("right_click");

		String result = DataPathParser.parse(source, "skill");
		assertEquals("fireball", result);
	}

	@Test
	void shouldParseSkillAttributeActivator() {
		SkillAttribute source = new SkillAttribute()
				.skill("fireball")
				.activator("right_click");

		String result = DataPathParser.parse(source, "activator");
		assertEquals("right_click", result);
	}

	@Test
	void shouldParseSkillAttributeVariable() {
		SkillAttribute source = new SkillAttribute()
				.variable("damage", 25);

		Integer result = DataPathParser.parse(source, "variables.damage");
		assertEquals(25, result);
	}

	@Test
	void shouldParseNestedSkillAttributeVariables() {
		SkillAttribute source = new SkillAttribute()
				.variable(
						"stats",
						Map.of(
								"damage", 25,
								"speed", 10
						)
				);

		Integer result = DataPathParser.parse(source, "variables.stats.damage");
		assertEquals(25, result);
	}

	@Test
	void shouldParseSkillAttributeInsideMap() {
		SkillAttribute attribute = new SkillAttribute()
				.skill("fireball");

		Map<String, Object> source = Map.of("skill", attribute);
		String result = DataPathParser.parse(source, "skill.skill");
		assertEquals("fireball", result);
	}

	@Test
	void shouldParseSkillAttributeInsideList() {
		SkillAttribute attribute = new SkillAttribute()
				.skill("fireball");

		Map<String, Object> source = Map.of("skills", List.of(attribute));
		String result = DataPathParser.parse(source, "skills.0.skill");
		assertEquals("fireball", result);
	}

	@Test
	void shouldReturnNullWhenSkillAttributeKeyDoesNotExist() {
		SkillAttribute source = new SkillAttribute()
				.skill("fireball");

		assertNull(DataPathParser.parse(source, "unknown"));
	}



	// Invalid Input
	@Test
	void shouldReturnNullWhenSourceIsNull() {
		assertNull(
				DataPathParser.parse(null, "name")
		);
	}

	@Test
	void shouldReturnNullWhenPathIsNull() {
		Map<String, Object> source = Map.of(
				"name", "Sword"
		);

		assertNull(
				DataPathParser.parse(source, null)
		);
	}

	@Test
	void shouldReturnNullWhenPathIsEmpty() {
		Map<String, Object> source = Map.of(
				"name", "Sword"
		);

		assertNull(
				DataPathParser.parse(source, "")
		);
	}

	@Test
	void shouldReturnNullWhenSourceIsUnsupported() {
		assertNull(
				DataPathParser.parse("Sword", "name")
		);
	}



	// Separator Handling
	@Test
	void shouldHandleRepeatedSeparators() {
		Map<String, Object> source = Map.of(
				"item", Map.of(
						"", Map.of(
								"name", "Sword"
						)
				)
		);

		String result = DataPathParser.parse(
				source,
				"item..name"
		);

		assertEquals("Sword", result);
	}

	@Test
	void shouldReturnNullWhenPathEndsWithSeparator() {
		Map<String, Object> source = Map.of(
				"item", Map.of(
						"name", "Sword"
				)
		);

		assertNull(
				DataPathParser.parse(source, "item.")
		);
	}

	@Test
	void shouldReturnNullWhenPathStartsWithSeparator() {
		Map<String, Object> source = Map.of(
				"item", "Sword"
		);

		assertNull(
				DataPathParser.parse(source, ".item")
		);
	}



	// Path Cache
	@Test
	void shouldReturnSameResultWhenParsingSamePathMultipleTimes() {
		Map<String, Object> source = Map.of(
				"item", Map.of(
						"name", "Sword"
				)
		);

		String first = DataPathParser.parse(
				source,
				"item.name"
		);

		String second = DataPathParser.parse(
				source,
				"item.name"
		);

		assertEquals(first, second);
		assertEquals("Sword", second);
	}

	@Test
	void shouldParseDifferentPathsIndependently() {
		Map<String, Object> source = Map.of(
				"item", Map.of(
						"name", "Sword",
						"damage", 25
				)
		);

		String name = DataPathParser.parse(
				source,
				"item.name"
		);

		Integer damage = DataPathParser.parse(
				source,
				"item.damage"
		);

		assertEquals("Sword", name);
		assertEquals(25, damage);
	}
}
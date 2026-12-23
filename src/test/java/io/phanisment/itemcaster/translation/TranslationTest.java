
package io.phanisment.itemcaster.translation;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.bukkit.configuration.ConfigurationSection;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TranslationTest {
	private ConfigurationSection config;
	private Translation translation;

	@BeforeEach
	void setUp() {
		config = mock(ConfigurationSection.class);
		translation = new Translation(config);
	}

	@Test
	void shouldReturnTranslatedText() {
		when(config.getString("item.sword", "item.sword"))
				.thenReturn("Iron Sword");

		assertEquals("Iron Sword", translation.get("item.sword"));
	}

	@Test
	void shouldReturnKeyWhenTranslationIsMissing() {
		when(config.getString("item.sword", "item.sword"))
				.thenReturn("item.sword");

		assertEquals("item.sword", translation.get("item.sword"));
	}

	@Test
	void shouldReturnKeyWhenConfigReturnsDefaultValue() {
		when(config.getString("item.sword", "item.sword"))
				.thenReturn("item.sword");

		assertEquals("item.sword", translation.get("item.sword"));
	}

	// Formatting
	@Test
	void shouldFormatTranslationArguments() {
		when(config.getString("message.hello", "message.hello"))
				.thenReturn("Hello, {0}!");

		assertEquals(
				"Hello, Steve!",
				translation.get("message.hello", "Steve")
		);
	}

	@Test
	void shouldFormatMultipleArguments() {
		when(config.getString("message.stats", "message.stats"))
				.thenReturn("{0} has {1} points.");

		assertEquals(
				"Steve has 100 points.",
				translation.get("message.stats", "Steve", 100)
		);
	}

	@Test
	void shouldReturnUnformattedTextWhenNoArgumentsAreProvided() {
		when(config.getString("message.hello", "message.hello"))
				.thenReturn("Hello, {0}!");

		assertEquals(
				"Hello, {0}!",
				translation.get("message.hello")
		);
	}

	@Test
	void shouldEscapeSingleQuotesBeforeFormatting() {
		when(config.getString("message.hello", "message.hello"))
				.thenReturn("It's {0}!");

		assertEquals(
				"It's Steve!",
				translation.get("message.hello", "Steve")
		);
	}

	@Test
	void shouldSupportNumericFormatting() {
		when(config.getString("message.price", "message.price"))
				.thenReturn("Price: {0,number}");

		assertEquals(
				"Price: 100",
				translation.get("message.price", 100)
		);
	}
}

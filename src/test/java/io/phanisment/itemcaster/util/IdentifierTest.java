
package io.phanisment.itemcaster.util;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class IdentifierTest {

	@Test
	void shouldParseNamespaceAndPath() throws IllegalIdentifierException {
		Identifier identifier = new Identifier("itemcaster:weapon/sword");

		assertEquals("itemcaster", identifier.namespace());
		assertEquals("weapon/sword", identifier.path());
	}

	@Test
	void shouldUseDefaultNamespaceWhenNamespaceIsMissing() throws IllegalIdentifierException {
		Identifier identifier = new Identifier("weapon/sword");

		assertEquals("minecraft", identifier.namespace());
		assertEquals("weapon/sword", identifier.path());
	}

	@Test
	void shouldUseDefaultNamespaceWhenNamespaceIsNull() throws IllegalIdentifierException {
		Identifier identifier = new Identifier(null, "sword");

		assertEquals("minecraft", identifier.namespace());
	}

	@Test
	void shouldUseDefaultNamespaceWhenNamespaceIsEmpty() throws IllegalIdentifierException {
		Identifier identifier = new Identifier("", "sword");

		assertEquals("minecraft", identifier.namespace());
	}

	@Test
	void shouldCreateIdentifierFromAnotherIdentifier() throws IllegalIdentifierException {
		Identifier original = new Identifier("itemcaster:sword");
		Identifier copy = new Identifier(original);

		assertEquals(original, copy);
		assertNotSame(original, copy);
	}

	@Test
	void shouldThrowWhenIdentifierIsNull() {
		assertThrows(
				IllegalIdentifierException.class,
				() -> new Identifier((String) null)
		);
	}

	@Test
	void shouldThrowWhenIdentifierIsEmpty() {
		assertThrows(
				IllegalIdentifierException.class,
				() -> new Identifier("")
		);
	}

	// Validation
	@Test
	void shouldAcceptValidNamespaceAndPath() {
		assertDoesNotThrow(
				() -> new Identifier("item_caster-1.0", "weapon/sword_01")
		);
	}

	@Test
	void shouldRejectUppercaseNamespace() {
		assertThrows(
				IllegalIdentifierException.class,
				() -> new Identifier("ItemCaster", "sword")
		);
	}

	@Test
	void shouldRejectInvalidNamespaceCharacters() {
		assertThrows(
				IllegalIdentifierException.class,
				() -> new Identifier("item caster", "sword")
		);
	}

	@Test
	void shouldRejectUppercasePath() {
		assertThrows(
				IllegalIdentifierException.class,
				() -> new Identifier("itemcaster", "Sword")
		);
	}

	@Test
	void shouldRejectInvalidPathCharacters() {
		assertThrows(
				IllegalIdentifierException.class,
				() -> new Identifier("itemcaster", "weapon sword")
		);
	}

	@Test
	void shouldRejectNullPath() {
		assertThrows(
				IllegalIdentifierException.class,
				() -> new Identifier("itemcaster", null)
		);
	}

	@Test
	void shouldRejectEmptyPath() {
		assertThrows(
				IllegalIdentifierException.class,
				() -> new Identifier("itemcaster", "")
		);
	}

	@Test
	void shouldAllowNamespaceSeparatorInsidePath() throws IllegalIdentifierException {
		Identifier identifier = new Identifier("itemcaster", "weapon:sword");

		assertEquals("weapon:sword", identifier.path());
	}

	// Static Factory Methods
	@Test
	void shouldCreateIdentifierUsingOf() {
		Identifier identifier = Identifier.of("itemcaster:sword");

		assertNotNull(identifier);
		assertEquals("itemcaster:sword", identifier.toString());
	}

	@Test
	void shouldCreateIdentifierUsingNamespaceAndPath() {
		Identifier identifier = Identifier.of("itemcaster", "sword");

		assertNotNull(identifier);
		assertEquals("itemcaster:sword", identifier.toString());
	}

	@Test
	void shouldReturnSameInstanceWhenUsingOfWithIdentifier() {
		Identifier original = new Identifier("itemcaster:sword");

		Identifier result = Identifier.of(original);

		assertSame(original, result);
	}

	// Equality & HashCode
	@Test
	void shouldBeEqualWhenNamespaceAndPathAreSame() {
		Identifier first = new Identifier("itemcaster:sword");
		Identifier second = new Identifier("itemcaster:sword");

		assertEquals(first, second);
	}

	@Test
	void shouldNotBeEqualWhenNamespaceIsDifferent() {
		Identifier first = new Identifier("itemcaster:sword");
		Identifier second = new Identifier("minecraft:sword");

		assertNotEquals(first, second);
	}

	@Test
	void shouldNotBeEqualWhenPathIsDifferent() {
		Identifier first = new Identifier("itemcaster:sword");
		Identifier second = new Identifier("itemcaster:axe");

		assertNotEquals(first, second);
	}

	@Test
	void shouldNotBeEqualToNull() {
		Identifier identifier = new Identifier("itemcaster:sword");

		assertNotEquals(null, identifier);
	}

	@Test
	void shouldNotBeEqualToDifferentObjectType() {
		Identifier identifier = new Identifier("itemcaster:sword");

		assertNotEquals("itemcaster:sword", identifier);
	}

	@Test
	void shouldReturnSameHashCodeForEqualIdentifiers() {
		Identifier first = new Identifier("itemcaster:sword");
		Identifier second = new Identifier("itemcaster:sword");

		assertEquals(first.hashCode(), second.hashCode());
	}

	// Comparable
	@Test
	void shouldCompareByNamespaceFirst() {
		Identifier first = new Identifier("itemcaster:sword");
		Identifier second = new Identifier("minecraft:sword");

		assertTrue(first.compareTo(second) < 0);
	}

	@Test
	void shouldCompareByPathWhenNamespaceIsSame() {
		Identifier first = new Identifier("itemcaster:axe");
		Identifier second = new Identifier("itemcaster:sword");

		assertTrue(first.compareTo(second) < 0);
	}

	@Test
	void shouldReturnZeroWhenIdentifiersAreEqual() {
		Identifier first = new Identifier("itemcaster:sword");
		Identifier second = new Identifier("itemcaster:sword");

		assertEquals(0, first.compareTo(second));
	}

	@Test
	void shouldReturnNamespaceAndPathSeparatedByColon() {
		Identifier identifier = new Identifier("itemcaster:weapon/sword");

		assertEquals("itemcaster:weapon/sword", identifier.toString());
	}
}
package io.phanisment.itemcaster;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import io.phanisment.itemcaster.hand.HandAbilityAttribute;
import io.phanisment.itemcaster.hand.HandCaster;
import io.phanisment.itemcaster.parser.DataPathParser;
import io.phanisment.itemcaster.profile.Profile;
import io.phanisment.itemcaster.profile.ProfileData;
import io.phanisment.itemcaster.profile.ProfileManager;
import io.phanisment.itemcaster.util.ItemUtil;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.jspecify.annotations.NonNull;

public final class ItemCasterPlaceholderExpansion extends PlaceholderExpansion {
	@Override
	public @NonNull String getAuthor() {
		return "Phanisment";
	}

	@Override
	public @NonNull String getIdentifier() {
		return "itemcaster";
	}

	@Override
	public @NonNull String getVersion() {
		return "0.1";
	}

	/**
	 * This is still in development, and this is crazy flexible lol but I'm really lazy to test it.
	 * <p>
	 * If you want example, you can just get all data in SkillAttribute instantly without me add all of it manually.
	 */
	@Override
	public String onPlaceholderRequest(Player player, String params) {
		ItemStack item = player.getInventory().getItemInMainHand();
		Profile profile = ProfileManager.get(player);
		ProfileData data = profile.getData();

		if (params.equalsIgnoreCase("mythic_item")) return Boolean.toString(ItemUtil.isMythicItem(item));
		else if (params.equalsIgnoreCase("hand_toggle")) return Boolean.toString(data.hand_toggle);
		else if (params.equals("hand_ability")) return data.hand_ability.toString();
		if (params.startsWith("hand_abilities.")) {
			int dot_loc = params.indexOf('.');
			if (dot_loc == -1 || dot_loc == params.length() - 1) return "";
			String path = params.substring(dot_loc + 1);

			HandAbilityAttribute attribute = HandCaster.getAbility(data.hand_ability);
			if (attribute == null || attribute.getAttributes() == null) return "";
			Object result = DataPathParser.parse(attribute.getAttributes(), path);
			return result != null ? String.valueOf(result) : "";
		}
		return null;
	}
}
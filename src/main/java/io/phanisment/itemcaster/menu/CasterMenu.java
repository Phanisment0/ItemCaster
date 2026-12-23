package io.phanisment.itemcaster.menu;

import io.lumine.mythic.bukkit.utils.config.properties.Property;
import io.lumine.mythic.bukkit.utils.config.properties.types.DoubleProp;
import io.lumine.mythic.bukkit.utils.config.properties.types.MenuProp;
import io.lumine.mythic.bukkit.utils.config.properties.types.StringProp;
import io.lumine.mythic.bukkit.utils.menu.EditableMenuBuilder;
import io.lumine.mythic.bukkit.utils.menu.ReloadableMenu;
import io.lumine.mythic.core.config.Scope;

import static io.phanisment.itemcaster.ItemCaster.inst;

import org.bukkit.entity.Player;

public abstract class CasterMenu<T> extends ReloadableMenu<T> {
	public static final StringProp MENU_CLICK_SOUND;
	public static final DoubleProp MENU_CLICK_PITCH;
	public static final DoubleProp MENU_CLICK_VOLUME;

	public CasterMenu(String path) {
		super(new MenuProp<>(inst(), inst().getPropertyFileInternal(inst().getResource(path)), "Menu", null));
	}

	public CasterMenu(String path, boolean build_on_open) {
		super(new MenuProp<>(inst(), inst().getPropertyFileInternal(inst().getResource(path)), "Menu", null), build_on_open);
	}

	public void close(Player player) {
		player.closeInventory();
	}

	public EditableMenuBuilder<T> addPageButtons(EditableMenuBuilder<T> builder) {
		builder.getIcon("NEXT_PAGE").ifPresent((icon) -> icon.getBuilder().click((_, player) -> {
			playMenuClick(player);
			this.nextPage(player);
		}));
		builder.getIcon("PREVIOUS_PAGE").ifPresent((icon) -> icon.getBuilder().click((_, player) -> {
			playMenuClick(player);
			this.previousPage(player);
		}));
		return builder;
	}

	public static void playMenuClick(Player player) {
		double volume = MENU_CLICK_VOLUME.get();
		double pitch = MENU_CLICK_PITCH.get();
		player.playSound(player.getLocation(), MENU_CLICK_SOUND.get(), (float)volume, (float)pitch);
	}

	static {
		MENU_CLICK_SOUND = Property.String(Scope.CONFIG_GENERAL, "Menus.ButtonClick.Sound", "item.armor.equip_turtle");
		MENU_CLICK_PITCH = Property.Double(Scope.CONFIG_GENERAL, "Menus.ButtonClick.Pitch", 2.0D);
		MENU_CLICK_VOLUME = Property.Double(Scope.CONFIG_GENERAL, "Menus.ButtonClick.Volume", 0.4D);
	}
}
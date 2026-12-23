package io.phanisment.itemcaster.menu.item;

import io.lumine.mythic.bukkit.utils.menu.EditableMenuBuilder;
import io.phanisment.itemcaster.menu.CasterMenu;
import io.phanisment.itemcaster.menu.MenuManager;
import org.bukkit.entity.Player;

public class ItemRemoveOptionMenu extends CasterMenu<ItemRemoveOptionMenuContext> {
	public ItemRemoveOptionMenu() {
		super("menus/remove-option.yml");
	}

	public void open(Player player, ItemRemoveOptionMenuContext ctx) {
		this.open(player, ctx, "Remove item: " + ctx.item().getId() + "?");
	}

	@Override
	public EditableMenuBuilder<ItemRemoveOptionMenuContext> build(EditableMenuBuilder<ItemRemoveOptionMenuContext> builder) {
		builder.getIcon("BUTTON_CANCEL").ifPresent(icon -> icon.getBuilder().click((_, p) -> MenuManager.ITEM_BROWSE.open(p)));
		builder.getIcon("BUTTON_CONFIRM").ifPresent(icon -> icon.getBuilder().click((ctx, p) -> {
			playMenuClick(p);
			ctx.item().delete();
			MenuManager.ITEM_BROWSE.open(p);
		}));
		return builder;
	}
}

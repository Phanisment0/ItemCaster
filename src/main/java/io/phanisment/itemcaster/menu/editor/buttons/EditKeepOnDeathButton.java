package io.phanisment.itemcaster.menu.editor.buttons;

import io.lumine.mythic.bukkit.utils.menu.Icon;
import io.lumine.mythic.bukkit.utils.menu.IconBuilder;
import io.phanisment.itemcaster.menu.editor.ItemEditorMenuContext;
import io.phanisment.itemcaster.util.CasterColorCode;
import org.bukkit.Material;

import java.util.List;

public class EditKeepOnDeathButton extends ItemEditorButton {

	public Icon<ItemEditorMenuContext> getIcon() {
		return IconBuilder.<ItemEditorMenuContext>create().material(Material.BLACK_DYE).name("Keep on Death").lore(ctx -> List.of(
			"<gray>Current: <white>" + ctx.item().getKeepOnDeath(),
			"",
			CasterColorCode.ORANGE + "✎ <gray>L - Toggle",
			CasterColorCode.MAGENTA + "☈ <gray>R - Unset"
		)).click((ctx, p) -> {
			ctx.item().setKeepOnDeath(!ctx.item().getKeepOnDeath());
			ctx.open(p);
		}).rightClick((ctx, p) -> {
			ctx.item().removeKeepOnDeath();
			ctx.open(p);
		}).build();
	}
}

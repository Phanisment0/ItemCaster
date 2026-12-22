package io.phanisment.itemcaster.listener;

import io.phanisment.itemcaster.item.CasterItem;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.Iterator;

public class PlayerListener implements Listener {

	@EventHandler(priority = EventPriority.HIGH)
	public void onPlayerDeath(PlayerDeathEvent e) {
		if (e.getKeepInventory()) return;

		Iterator<ItemStack> drops = e.getDrops().iterator();
		while (drops.hasNext()) {
			ItemStack item = drops.next();
			ItemMeta meta = item.getItemMeta();
			if (meta == null) continue;
			if (meta.getPersistentDataContainer().has(CasterItem.KEEP_ON_DEATH, PersistentDataType.BYTE)) {
				e.getItemsToKeep().add(item);
				drops.remove();
			}
		}
	}
}
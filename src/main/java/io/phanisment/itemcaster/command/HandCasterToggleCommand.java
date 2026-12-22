package io.phanisment.itemcaster.command;

import static io.phanisment.itemcaster.ItemCaster.lang;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;

import io.phanisment.itemcaster.profile.Profile;
import io.phanisment.itemcaster.profile.ProfileData;
import io.phanisment.itemcaster.profile.ProfileManager;
import io.phanisment.itemcaster.util.CasterLogger;
import org.jspecify.annotations.NonNull;

public class HandCasterToggleCommand implements TabExecutor {

	@Override
	public boolean onCommand(@NonNull CommandSender sender, @NonNull Command command, @NonNull String label, String[] args) {
		Profile profile = ProfileManager.get((Player)sender);
		ProfileData data = profile.getData();
		data.hand_toggle = !data.hand_toggle;
		profile.save();

		if (args.length == 1 && Objects.equals(args[0], "off")) return true;
		CasterLogger.send(sender, lang().get("handcaster-toggle", (data.hand_toggle ? "<green>True" : "<red>False")));
		return true;
	}

	@Override
	public List<String> onTabComplete(@NonNull CommandSender sender, @NonNull Command command, @NonNull String label, String[] args) {
		List<String> result = new ArrayList<>();
		if (args.length == 1) {
			result.add("off");
			result.add("<Type `off` to disable message>");
		}
		return result;
	}
}
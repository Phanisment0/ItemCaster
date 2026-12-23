Template
---
*.*.*
# User (Optional)
## New Features
- ...

## Fixes
- ...

## Removed Features
- ...

## Changes
- ...

# Developer (Optional)
## Added
- ...

## Fixes
- ...

## Removed
- ...

## Changes
- ...

# Note (Optional)

---

[unreleases]
<!-- ... --->

---

2.3.1
## Changes
- When you remove item will require to confirm removal instead of just remove the item.

# Developer
## Added
- Add more test unit

## Changes
- Cached prefix message
- Refactor `Identifier`
- Refactor `DataPathParser`

---

2.3.0
## New Features
- Add item Options `KeepOnDeath` with its button in menu.

## Removed Features
- Delete Activator `TELEPORTED_BY_CHORUS_FRUIT`, because in newer version has changed with event CHORUS_FRUIT.

# Developer
## Added
- Add testing unit(The test is empty but for now ill focus to improve the code instead of adding more features).

## Changes
- Move code environment to IntelliJ.
- Move dependency versions control in `gradle.poperties` to `gradle/libs.versions.toml`
- Refactor class `SkillAttribute`

---

2.2.1-fix
## Fix
- Remove debugging message.

---

2.2.1
## New Features
- Translation language config for `en_us`(English) NOTE: Message that can be translated is small, I will add more in future(I had hard time on make menu translatable).

## Fixes
- Fix show cooldown not working.

---

2.2.0
## New Features
- New Activator is added.

## Fixes
- #1 In newer version of MythicMobs has change in there code. if you use this version on older version on MythicMobs will not support.

## Changes
- Menu is rewrite to use MythicMobs menu library
- This plugin doest need plugin NBTAPI again as dependency and use MythicMobs nbt handler library.

---

2.1.0
## New Features
- Added Commands
- Added Menu Editor (Not Really stable)
- Add support for plugin CraftEngine
- Add Casting skill from hand
- Add PlaceholderAPI(Still in development, some works but some maybe not).
- Add Placeholder(NOTE: not placeholder from PAPI).
- Add Support for AuraSkills.
- New changelog file (Agil: I think this will need more effort to make lol)

## Changes
- Change max cooldown value location to mythicmobs, then when you not set cooldown in ItemCaster but in MythicMobs skill config will use the config instead.
- Change config system to normal Bukkit.

## Changes for Developer
- Change code for other plugin support.
- Conditions & Mechanic register reflection change to using mythicmobs api instead and registered static(i not make it flexible).
- New Parser for parsing List/Map data.

## Fixes
- Fix cooldown skill in item is overridden
- Fix skill that cast form ItemCaster, doest have damage

## Removed Features
- remove recipe class because I think you can just use plugin like Nexo/CraftEngine/ItemsAdder/Oraxe for making crafting recipe
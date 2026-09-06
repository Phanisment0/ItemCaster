Template
---
*.*.*
## New Features
- ...

## Fixes
- ...

## Removed Features
- ...

## Changes
- ...

---

2.2.1
## New Features
- Translation language config for `en_us`(English) NOTE: Message that can be translated is fery small, i will add more in future(I had hard time on make menu translateable).

## Fixes
- Fix show cooldown not working.

---

2.2.0
## New Features
- New Activator is added.

## Fixes
- #1 In newer version of MythicMobs has change in there code. if you use this version on older version on MythicMobs will not supported.

## Changes
- Menu is rewirte to use MythicMobs menu library
- This plugin doest need plugin NBTAPI again as dependency and use MythicMobs nbt handler library.

---

2.1.0
## New Features
- Added Commands
- Added Menu Editor (Not Really stable)
- Add support for plugin CraftEngine
- Add Casting skill from hand
- Add PlaceholderAPI(Still in development, some works but some mybe not).
- Add Placeholder(NOTE: not placeholder from papi).
- Add Support for AuraSkills.
- New changelog file (agil: i think this will need more effort to make lol)

## Changes
- Change max cooldown value location to mythicmobs, then when you not set cooldown in ItemCaster but in MythicMobs skill config will use the config instead.
- Change config system to normal bukkit.

## Changes for Developer
- Change code for other plugin support.
- Conditions & Mechanic register reflection change to using mythicmobs api instead and registered static(i not make it flexible).
- New Parser for parsing List/Map data.

## Fixes
- Fix cooldown skill in item is override
- Fix skill that cast form ItemCaster, doest have damage

## Removed Features
- remove recipe class beacuse i think you can just use plugin like Nexo/CraftEngine/ItemsAdder/Oraxe for making crafting recipe
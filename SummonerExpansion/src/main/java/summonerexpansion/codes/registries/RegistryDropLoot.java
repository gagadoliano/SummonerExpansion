package summonerexpansion.codes.registries;

import necesse.entity.mobs.friendly.critters.*;
import necesse.entity.mobs.hostile.*;
import necesse.inventory.lootTable.lootItem.ChanceLootItem;

public class RegistryDropLoot
{
    public static void registerLoot()
    {
        //Forest
        CaveMoleMob.lootTable.items.add(
                new ChanceLootItem(0.001F, "magiccopperlamp", 1)
        );
        SkeletonMinerMob.lootTable.items.add(
                new ChanceLootItem(0.001F, "magictungstenlamp", 1)
        );
        //Snow
        FrostSentryMob.lootTable.items.add(
                new ChanceLootItem(0.15F, "frostsentrycore", 1)
        );
        //Swamp
        SwampSlimeMob.lootTable.items.add(
                new ChanceLootItem(0.10F, "swampslime", 1)
        );
        GiantSwampSlimeMob.lootTable.items.add(
                new ChanceLootItem(0.10F, "swampslime", 1)
        );
        SwampShooterMob.lootTable.items.add(
                new ChanceLootItem(0.001F, "swampshooterdoll", 1)
        );
        SwampShooterMob.lootTable.items.add(
                new ChanceLootItem(0.01F, "leafshotpack", 1)
        );
        //Dungeon
        EnchantedZombieMob.lootTable.items.add(
                new ChanceLootItem(0.05F, "spoiledfood", 4)
        );
        EnchantedZombieArcherMob.lootTable.items.add(
                new ChanceLootItem(0.05F, "spoiledfood", 4)
        );
        EnchantedCrawlingZombieMob.lootTable.items.add(
                new ChanceLootItem(0.05F, "spoiledfood", 4)
        );
        VoidApprentice.lootTable.items.add(
                new ChanceLootItem(0.001F, "glyphtrapbounce", 1)
        );
        VoidApprentice.lootTable.items.add(
                new ChanceLootItem(0.001F, "glyphtrapchicken", 1)
        );
        VoidApprentice.lootTable.items.add(
                new ChanceLootItem(0.001F, "glyphtrapreversedamage", 1)
        );
        //Incursion
        ArcanicPylonMob.lootTable.items.add(
                new ChanceLootItem(0.001F, "arcanicchest", 1)
        );
        //Critters
        MouseMob.lootTable.items.add(
                new ChanceLootItem(0.001F, "cheese", 1)
        );
        SpiderCritterMob.lootTable.items.add(
                new ChanceLootItem(0.001F, "cavespidergland", 1)
        );
    }
}
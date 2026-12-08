package summonerexpansion.codes.recipes;

import necesse.inventory.recipe.Ingredient;
import necesse.inventory.recipe.Recipe;
import necesse.inventory.recipe.Recipes;

import static summonerexpansion.codes.registries.RegistryTechs.*;

public class RegistryRecipeTrinkets
{
    public static void registerRecipes()
    {
        RegistryRecipeTrinkets.registerTier1();
        RegistryRecipeTrinkets.registerTier2();
        RegistryRecipeTrinkets.registerTier3();
        RegistryRecipeTrinkets.registerTier4();
        RegistryRecipeTrinkets.registerVanilla();
    }

    public static void registerTier1()
    {
        Recipes.registerModRecipe(new Recipe(
                "mesmercharm",
                1,
                SUMMONTABLECRAFT,
                new Ingredient[]{
                        new Ingredient("mesmertablet", 1),
                        new Ingredient("zephyrcharm", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "lightningamulet",
                1,
                SUMMONTABLECRAFT,
                new Ingredient[]{
                        new Ingredient("lightninghammer", 1),
                        new Ingredient("voidshard", 15)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "cactusemblem",
                1,
                SUMMONTABLECRAFT,
                new Ingredient[]{
                        new Ingredient("cactussapling", 25),
                        new Ingredient("thornspotion", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "livingarmorstand",
                1,
                SUMMONTABLECRAFT,
                new Ingredient[]{
                        new Ingredient("resistancepotion", 5),
                        new Ingredient("armorstand", 1)
                }
        ));
    }

    public static void registerTier2()
    {
        Recipes.registerModRecipe(new Recipe(
                "demonicpolarclaw",
                1,
                SUMMONTABLECRAFT2,
                new Ingredient[]{
                        new Ingredient("polarclaw", 1),
                        new Ingredient("demonclaw", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "frozenassassinscowl",
                1,
                SUMMONTABLECRAFT2,
                new Ingredient[]{
                        new Ingredient("assassinscowl", 1),
                        new Ingredient("frozenwave", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "overchargedvoidshards",
                1,
                SUMMONTABLECRAFT2,
                new Ingredient[]{
                        new Ingredient("voidshard", 50),
                        new Ingredient("manapotion", 10),
                        new Ingredient("manaregenpotion", 10)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "overchargedtitaniumshards",
                1,
                SUMMONTABLECRAFT2,
                new Ingredient[]{
                        new Ingredient("overchargedvoidshards", 1),
                        new Ingredient("titaniumbar", 15)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "inducingsatchel",
                1,
                SUMMONTABLECRAFT2,
                new Ingredient[]{
                        new Ingredient("explorersatchel", 1),
                        new Ingredient("inducingamulet", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "geniewish",
                1,
                SUMMONTABLECRAFT2,
                new Ingredient[]{
                        new Ingredient("genielamp", 1),
                        new Ingredient("goldbar", 10),
                        new Ingredient("coin", 999)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "bullhead",
                1,
                SUMMONTABLECRAFT2,
                new Ingredient[]{
                        new Ingredient("cowskull", 1),
                        new Ingredient("beef", 12),
                        new Ingredient("leather", 25)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "definitiveshell",
                1,
                SUMMONTABLECRAFT2,
                new Ingredient[]{
                        new Ingredient("cactusemblem", 1),
                        new Ingredient("shellofretribution", 1),
                        new Ingredient("guardianshell", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "battleskull",
                1,
                SUMMONTABLECRAFT2,
                new Ingredient[]{
                        new Ingredient("necroticsoulskull", 1),
                        new Ingredient("duelistdolls", 1),
                        new Ingredient("flowerbrooch", 1)
                }
        ));
    }

    public static void registerTier3()
    {
        Recipes.registerModRecipe(new Recipe(
                "shadowhorrorcape",
                1,
                SUMMONTABLECRAFT3,
                new Ingredient[]{
                        new Ingredient("vampiresgift", 1),
                        new Ingredient("purehorror", 10)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "galvanicamulet",
                1,
                SUMMONTABLECRAFT3,
                new Ingredient[]{
                        new Ingredient("lightningamulet", 1),
                        new Ingredient("runestone", 15),
                        new Ingredient("tungstenbar", 10)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "bonepile",
                1,
                SUMMONTABLECRAFT3,
                new Ingredient[]{
                        new Ingredient("bonehilt", 1),
                        new Ingredient("skull", 1),
                        new Ingredient("ectoplasm", 15)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "essenceofcompanionship",
                1,
                SUMMONTABLECRAFT3,
                new Ingredient[]{
                        new Ingredient("companionlocket", 1),
                        new Ingredient("essenceofrebirth", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "hystericalmirror",
                1,
                SUMMONTABLECRAFT3,
                new Ingredient[]{
                        new Ingredient("scryingmirror", 1),
                        new Ingredient("hysteriatablet", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "spelltablet",
                1,
                SUMMONTABLECRAFT3,
                new Ingredient[]{
                        new Ingredient("spellstone", 1),
                        new Ingredient("hysteriatablet", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "challengerarmorpiece",
                1,
                SUMMONTABLECRAFT3,
                new Ingredient[]{
                        new Ingredient("manica", 1),
                        new Ingredient("claygauntlet", 1),
                        new Ingredient("challengerspauldron", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "summonergambit",
                1,
                SUMMONTABLECRAFT3,
                new Ingredient[]{
                        new Ingredient("summonfoci", 1),
                        new Ingredient("foolsgambit", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "strangecookpot",
                1,
                SUMMONTABLECRAFT3,
                new Ingredient[]{
                        new Ingredient("cookingpot", 1),
                        new Ingredient("frogleg", 20),
                        new Ingredient("swamplarva", 10),
                        new Ingredient("healthpotion", 5)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "jellyessenceeggs",
                1,
                SUMMONTABLECRAFT3,
                new Ingredient[]{
                        new Ingredient("jellyfishbowl", 1),
                        new Ingredient("fishianeggs", 1),
                        new Ingredient("essenceofrebirth", 1),
                        new Ingredient("agedchampionscabbard", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "demoniccontract",
                1,
                SUMMONTABLECRAFT3,
                new Ingredient[]{
                        new Ingredient("demonicbar", 20),
                        new Ingredient("ectoplasm", 10),
                        new Ingredient("stackofpaper", 5),
                        new Ingredient("bloodstains", 5)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "passbook",
                1,
                SUMMONTABLECRAFT3,
                new Ingredient[]{
                        new Ingredient("demoniccontract", 1),
                        new Ingredient("timeworncoins", 1),
                        new Ingredient("divorcepapers", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "dragonicflames",
                1,
                SUMMONTABLECRAFT3,
                new Ingredient[]{
                        new Ingredient("phoenixfeather", 20),
                        new Ingredient("livingash", 2),
                        new Ingredient("charredbark", 75)
                }
        ));
    }

    public static void registerTier4()
    {
        Recipes.registerModRecipe(new Recipe(
                "mesmersatchel",
                1,
                SUMMONTABLECRAFT4,
                new Ingredient[]{
                        new Ingredient("mesmercharm", 1),
                        new Ingredient("inducingsatchel", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "calmminerslantern",
                1,
                SUMMONTABLECRAFT4,
                new Ingredient[]{
                        new Ingredient("calmingminersbouquet", 1),
                        new Ingredient("minersprosthetic", 1),
                        new Ingredient("diggingclaw", 1),
                        new Ingredient("toolbox", 1),
                        new Ingredient("willowisplantern", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "unstablemagicteapot",
                1,
                SUMMONTABLECRAFT4,
                new Ingredient[]{
                        new Ingredient("magicteapot", 1),
                        new Ingredient("strangecookpot", 1),
                        new Ingredient("unlabeledpotion", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "balancedsummonerboard",
                1,
                SUMMONTABLECRAFT4,
                new Ingredient[]{
                        new Ingredient("balancedfrostfirefoci", 1),
                        new Ingredient("spiritboard", 1),
                        new Ingredient("summonersbestiary", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "transplantedheart",
                1,
                SUMMONTABLECRAFT4,
                new Ingredient[]{
                        new Ingredient("clockworkheart", 1),
                        new Ingredient("frozensoul", 1),
                        new Ingredient("lifependant", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "scryingmagicianscard",
                1,
                SUMMONTABLECRAFT4,
                new Ingredient[]{
                        new Ingredient("hystericalmirror", 1),
                        new Ingredient("spelltablet", 1),
                        new Ingredient("scryingcards", 1),
                        new Ingredient("forbiddenspellbook", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "frenzystonering",
                1,
                SUMMONTABLECRAFT4,
                new Ingredient[]{
                        new Ingredient("bloodstonering", 1),
                        new Ingredient("frenzyorb", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "frenzyhorrorcape",
                1,
                SUMMONTABLECRAFT4,
                new Ingredient[]{
                        new Ingredient("frenzystonering", 1),
                        new Ingredient("shadowhorrorcape", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "necroticclaw",
                1,
                SUMMONTABLECRAFT4,
                new Ingredient[]{
                        new Ingredient("demonicpolarclaw", 1),
                        new Ingredient("bonepile", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "necromancerarmor",
                1,
                SUMMONTABLECRAFT4,
                new Ingredient[]{
                        new Ingredient("frozenassassinscowl", 1),
                        new Ingredient("frenzyhorrorcape", 1),
                        new Ingredient("necroticclaw", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "bagofarrows",
                1,
                SUMMONTABLECRAFT4,
                new Ingredient[]{
                        new Ingredient("ammobox", 1),
                        new Ingredient("magicalquiver", 1),
                        new Ingredient("gelatincasings", 1),
                        new Ingredient("piratetelescope", 1),
                        new Ingredient("ninjasmark", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "littleangel",
                1,
                SUMMONTABLECRAFT4,
                new Ingredient[]{
                        new Ingredient("summonergambit", 1),
                        new Ingredient("spiritgreaves", 1),
                        new Ingredient("secondwindcharm", 1),
                        new Ingredient("blinkscepter", 1),
                        new Ingredient("ancientrelics", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "magicianboard",
                1,
                SUMMONTABLECRAFT4,
                new Ingredient[]{
                        new Ingredient("balancedsummonerboard", 1),
                        new Ingredient("scryingmagicianscard", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "companionsatchels",
                1,
                SUMMONTABLECRAFT4,
                new Ingredient[]{
                        new Ingredient("mesmersatchel", 1),
                        new Ingredient("essenceofcompanionship", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "littlemecha",
                1,
                SUMMONTABLECRAFT4,
                new Ingredient[]{
                        new Ingredient("littleangel", 1),
                        new Ingredient("transplantedheart", 1),
                        new Ingredient("challengerarmorpiece", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "jonastrophy",
                1,
                SUMMONTABLECRAFT4,
                new Ingredient[]{
                        new Ingredient("jonasgambit", 1),
                        new Ingredient("livingarmorstand", 1),
                        new Ingredient("silvergoblet", 1)
                }
        ));

        Recipes.registerModRecipe(new Recipe(
                "crystalamalgamation",
                1,
                SUMMONTABLECRAFT4,
                new Ingredient[]{
                        new Ingredient("ruby", 100),
                        new Ingredient("sapphire", 100),
                        new Ingredient("emerald", 100),
                        new Ingredient("amethyst", 100),
                        new Ingredient("topaz", 100),
                        new Ingredient("pearlescentdiamond", 1)
                }
        ));
    }

    public static void registerVanilla()
    {
        Recipes.registerModRecipe(new Recipe(
                "foolsgambit",
                1,
                SUMMONTABLECRAFT4,
                new Ingredient[]{
                        new Ingredient("shadowessence", 30)
                }
        ));
        Recipes.registerModRecipe(new Recipe(
                "inducingamulet",
                1,
                SUMMONTABLECRAFT4,
                new Ingredient[]{
                        new Ingredient("cryoessence", 30)
                }
        ));
        Recipes.registerModRecipe(new Recipe(
                "companionlocket",
                1,
                SUMMONTABLECRAFT4,
                new Ingredient[]{
                        new Ingredient("primordialessence", 30)
                }
        ));
        Recipes.registerModRecipe(new Recipe(
                "mesmertablet",
                1,
                SUMMONTABLECRAFT4,
                new Ingredient[]{
                        new Ingredient("bioessence", 30)
                }
        ));
        Recipes.registerModRecipe(new Recipe(
                "summonersbestiary",
                1,
                SUMMONTABLECRAFT4,
                new Ingredient[]{
                        new Ingredient("bloodessence", 30)
                }
        ));
        Recipes.registerModRecipe(new Recipe(
                "jonasgambit",
                1,
                SUMMONTABLECRAFT4,
                new Ingredient[]{
                        new Ingredient("ascendedshard", 5),
                        new Ingredient("radiatedessence", 10),
                        new Ingredient("crystalessence", 10),
                        new Ingredient("spideressence", 10),
                        new Ingredient("bloodessence", 10),
                        new Ingredient("slimeessence", 10)
                }
        ));
    }
}
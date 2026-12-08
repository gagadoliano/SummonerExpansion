package summonerexpansion.items.tools;

import necesse.engine.localization.Localization;
import necesse.gfx.gameTooltips.ListGameTooltips;
import necesse.inventory.item.toolItem.ToolDamageItem;
import necesse.inventory.item.toolItem.ToolType;
import necesse.inventory.lootTable.presets.ToolsLootTable;

public class AncientWoodStick extends ToolDamageItem
{
    public AncientWoodStick()
    {
        super(2650, ToolsLootTable.tools);
        this.setItemCategory("equipment", "tools", "pickaxes");
        this.keyWords.add("pickaxe");
        this.toolType = ToolType.ALL;
        this.animAttacks = 2;
        this.width = 10.0F;
        this.attackAnimTime.setBaseValue(400);
        this.toolDps.setBaseValue(250);
        this.toolTier.setBaseValue(10);
        this.attackDamage.setBaseValue((float)40);
        this.attackRange.setBaseValue(60);
        this.knockback.setBaseValue(60);
        this.rarity = Rarity.EPIC;
    }

    protected void addToolTooltips(ListGameTooltips tooltips)
    {
        tooltips.add(Localization.translate("itemtooltip", "ancientwoodsticktip"));
    }
}

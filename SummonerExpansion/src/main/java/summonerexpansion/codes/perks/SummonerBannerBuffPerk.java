package summonerexpansion.codes.perks;

import necesse.engine.incursionPerkTree.IncursionPerk;
import necesse.level.maps.IncursionLevel;
import necesse.level.maps.incursion.AltarData;
import summonerexpansion.codes.events.SummonerBannerBuffsLevelEvent;

public class SummonerBannerBuffPerk extends IncursionPerk
{
    public SummonerBannerBuffPerk(Integer tier, int perkCost, int xPositionOnPerkTree, IncursionPerk... prerequisitePerkRequired)
    {
        super(tier, perkCost, xPositionOnPerkTree, true, prerequisitePerkRequired);
    }

    public void onIncursionLevelGenerated(IncursionLevel level, AltarData altarData, int modifierIndex)
    {
        SummonerBannerBuffsLevelEvent event = new SummonerBannerBuffsLevelEvent();
        level.entityManager.events.add(event);
        level.gndData.setInt(this.getStringID() + modifierIndex, event.getUniqueID());
    }
}
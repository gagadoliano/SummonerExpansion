package summonerexpansion.codes.registries;

import necesse.engine.incursionPerkTree.IncursionPerk;
import summonerexpansion.codes.perks.*;

import static necesse.engine.registries.IncursionPerksRegistry.*;

public class RegistryPerks
{
    public static IncursionPerk HORROR_SPIRIT_REWARD;
    public static IncursionPerk SUMMONER_BANNER_REWARD;

    public static void registerPerks()
    {
        HORROR_SPIRIT_REWARD = registerPerk("horrorspiritreward", new HorrorSpiritRewardPerk(3, 75, 6, CAVELINGS_CAN_SPAWN));
        SUMMONER_BANNER_REWARD = registerPerk("summonerbannerbuff", new SummonerBannerBuffPerk(5, 175, 3, RAVEN_INVADERS));
    }
}
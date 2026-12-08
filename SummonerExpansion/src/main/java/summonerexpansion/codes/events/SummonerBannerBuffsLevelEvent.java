package summonerexpansion.codes.events;

import necesse.engine.network.NetworkClient;
import necesse.engine.registries.BuffRegistry;
import necesse.engine.util.GameUtils;
import necesse.entity.levelEvent.LevelEvent;
import necesse.entity.mobs.buffs.ActiveBuff;
import summonerexpansion.codes.registries.RegistryBuffs;

public class SummonerBannerBuffsLevelEvent extends LevelEvent
{
    public SummonerBannerBuffsLevelEvent()
    {
        super(true);
        this.shouldSave = true;
    }

    public void serverTick()
    {
        super.serverTick();
        this.updateClientBuffs();
    }

    public void clientTick()
    {
        super.clientTick();
        this.updateClientBuffs();
    }

    public void updateClientBuffs()
    {
        GameUtils.streamNetworkClients(this.level).filter(NetworkClient::hasSpawned).forEach((client) -> {
            client.playerMob.buffManager.addBuff(new ActiveBuff(RegistryBuffs.BannerBuffs.RESILIENCEBOOST, client.playerMob, 1, null), false);
            client.playerMob.buffManager.addBuff(new ActiveBuff(RegistryBuffs.BannerBuffs.BOUNCEBOOST, client.playerMob, 1, null), false);
            client.playerMob.buffManager.addBuff(new ActiveBuff(RegistryBuffs.BannerBuffs.ESSENCEBOOST, client.playerMob, 1, null), false);
            client.playerMob.buffManager.addBuff(new ActiveBuff(RegistryBuffs.BannerBuffs.STAMINABOOST, client.playerMob, 1, null), false);
            client.playerMob.buffManager.addBuff(new ActiveBuff(RegistryBuffs.BannerBuffs.PICKUPBOOST, client.playerMob, 1, null), false);
            client.playerMob.buffManager.addBuff(new ActiveBuff(RegistryBuffs.BannerBuffs.DASHBOOST, client.playerMob, 1, null), false);
            client.playerMob.buffManager.addBuff(new ActiveBuff(RegistryBuffs.BannerBuffs.MANABOOST, client.playerMob, 1, null), false);
        });
    }

    public boolean isNetworkImportant() {
        return true;
    }
}
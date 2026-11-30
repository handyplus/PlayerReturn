package cn.handyplus.pln.command.admin;

import cn.handyplus.lib.command.HandyTab;
import cn.handyplus.lib.command.IHandyCommandEvent;
import cn.handyplus.lib.util.AssertUtil;
import cn.handyplus.lib.util.BaseUtil;
import cn.handyplus.lib.util.MessageUtil;
import cn.handyplus.pln.constants.CommandChildTypeEnum;
import cn.handyplus.pln.service.ReturnPlayerTimeService;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * 回归积分管理
 * 子命令 give｜set｜take
 *
 * @author handy
 */
public class CoinCommand implements IHandyCommandEvent {
    @Override
    public String command() {
        return "coin";
    }

    @Override
    public String permission() {
        return "playerReturn.coin";
    }

    @Override
    public boolean isAsync() {
        return true;
    }

    @Override
    public void onCommand(CommandSender sender, Command command, String s, String[] args) {
        // 参数是否正常
        AssertUtil.notTrue(args.length < 4, BaseUtil.getLangMsg("paramFailureMsg"));
        // 数量
        Integer amount = AssertUtil.isNumericToInt(args[3], BaseUtil.getLangMsg("amountFailureMsg"));
        if (amount < 1) {
            MessageUtil.sendMessage(sender, BaseUtil.getLangMsg("amountFailureMsg"));
            return;
        }
        boolean rst;
        // 玩家uuid
        UUID playerUuid = this.getPlayerUuid(args[2]);
        // 操作类型
        switch (CommandChildTypeEnum.getEnum(args[1], "coin")) {
            case COIN_GIVE:
                rst = ReturnPlayerTimeService.getInstance().give(playerUuid, amount);
                break;
            case COIN_SET:
                rst = ReturnPlayerTimeService.getInstance().set(playerUuid, amount);
                break;
            case COIN_TAKE:
                rst = ReturnPlayerTimeService.getInstance().take(playerUuid, amount);
                break;
            default:
                MessageUtil.sendMessage(sender, BaseUtil.getLangMsg(("typeFailureMsg")));
                return;
        }
        MessageUtil.sendMessage(sender, BaseUtil.getLangMsg(rst ? "succeedMsg" : "noReturnMsg"));
    }

    @Override
    public void tab(@NotNull HandyTab tab) {
        tab.next(CommandChildTypeEnum.getChildTypeList("coin"))
                .nextNull()
                .nextLang("tabHelp.coinAmount");
    }

    /**
     * 根据玩家名获取玩家uuid
     *
     * @param playerName 玩家名
     * @return 玩家uuid
     */
    private UUID getPlayerUuid(String playerName) {
        Player player = Bukkit.getPlayerExact(playerName);
        if (player != null) {
            return player.getUniqueId();
        }
        OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(playerName);
        return offlinePlayer.getUniqueId();
    }

}

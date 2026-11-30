package cn.handyplus.pln.service;

import cn.handyplus.lib.db.Db;
import cn.handyplus.pln.enter.ReturnPlayerInfo;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * 玩家信息
 *
 * @author handy
 */
public class ReturnPlayerInfoService {

    private ReturnPlayerInfoService() {
    }

    private static class SingletonHolder {
        private static final ReturnPlayerInfoService INSTANCE = new ReturnPlayerInfoService();
    }

    public static ReturnPlayerInfoService getInstance() {
        return SingletonHolder.INSTANCE;
    }

    /**
     * 新增
     *
     * @param returnPlayer 入参
     */
    public void putIfAbsent(ReturnPlayerInfo returnPlayer) {
        Optional<ReturnPlayerInfo> returnPlayerInfoOptional = this.findByPlayerUuid(returnPlayer.getPlayerUuid());
        if (returnPlayerInfoOptional.isPresent()) {
            return;
        }
        Db.use(ReturnPlayerInfo.class).execution().insert(returnPlayer);
    }

    /**
     * 根据 playerUuid 查询
     *
     * @param playerUuid 玩家uuid
     * @return 成功
     */
    public Optional<ReturnPlayerInfo> findByPlayerUuid(UUID playerUuid) {
        Db<ReturnPlayerInfo> use = Db.use(ReturnPlayerInfo.class);
        use.where().eq(ReturnPlayerInfo::getPlayerUuid, playerUuid);
        return use.execution().selectOne();
    }

    /**
     * 根据 playerUuid 更改登录时间
     *
     * @param playerUuid   玩家uuid
     * @param playerName   玩家名
     * @param lastJoinTime 加入时间
     */
    public void updateLastJoinTimeByPlayerUuid(UUID playerUuid, String playerName, Date lastJoinTime) {
        Db<ReturnPlayerInfo> db = Db.use(ReturnPlayerInfo.class);
        db.update().set(ReturnPlayerInfo::getLastJoinTime, lastJoinTime)
                .set(ReturnPlayerInfo::getPlayerName, playerName);
        db.where().eq(ReturnPlayerInfo::getPlayerUuid, playerUuid);
        db.execution().update();
    }

    /**
     * 根据 playerUuid 更改离线时间
     *
     * @param playerUuid   玩家uuid
     * @param playerName   玩家名
     * @param lastQuitTime 离线时间
     */
    public void updateLastQuitTimeByPlayerUuid(UUID playerUuid, String playerName, Date lastQuitTime) {
        Db<ReturnPlayerInfo> db = Db.use(ReturnPlayerInfo.class);
        db.update().set(ReturnPlayerInfo::getLastQuitTime, lastQuitTime)
                .set(ReturnPlayerInfo::getPlayerName, playerName);
        db.where().eq(ReturnPlayerInfo::getPlayerUuid, playerUuid);
        db.execution().update();
    }

    /**
     * 查询全部
     *
     * @return list
     */
    public List<ReturnPlayerInfo> findAll() {
        return Db.use(ReturnPlayerInfo.class).execution().list();
    }

}
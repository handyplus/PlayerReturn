package cn.handyplus.pln.service;

import cn.handyplus.lib.core.CollUtil;
import cn.handyplus.lib.db.Db;
import cn.handyplus.pln.enter.ReturnPlayerSignIn;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * 回归玩家签到
 *
 * @author handy
 */
public class ReturnPlayerSignInService {

    private ReturnPlayerSignInService() {
    }

    private static class SingletonHolder {
        private static final ReturnPlayerSignInService INSTANCE = new ReturnPlayerSignInService();
    }

    public static ReturnPlayerSignInService getInstance() {
        return SingletonHolder.INSTANCE;
    }

    /**
     * 新增
     *
     * @param returnPlayerSignIn 入参
     * @return id
     */
    public long add(ReturnPlayerSignIn returnPlayerSignIn) {
        return Db.use(ReturnPlayerSignIn.class).execution().insert(returnPlayerSignIn);
    }

    /**
     * 根据 playerUuid 查询
     *
     * @param returnPlayerTimeId 回归id
     * @param playerUuid         玩家uuid
     * @return ReturnPlayerSignIn
     */
    public List<ReturnPlayerSignIn> findByPlayerUuid(Integer returnPlayerTimeId, UUID playerUuid) {
        Db<ReturnPlayerSignIn> use = Db.use(ReturnPlayerSignIn.class);
        use.where().eq(ReturnPlayerSignIn::getPlayerUuid, playerUuid)
                .eq(ReturnPlayerSignIn::getReturnPlayerTimeId, returnPlayerTimeId);
        return use.execution().list();
    }

    /**
     * 查询map
     *
     * @param returnPlayerTimeId 回归id
     * @param playerUuid         玩家uuid
     * @return map key day
     */
    public Map<Integer, ReturnPlayerSignIn> findMapByPlayerUuid(Integer returnPlayerTimeId, UUID playerUuid) {
        List<ReturnPlayerSignIn> signInList = this.findByPlayerUuid(returnPlayerTimeId, playerUuid);
        if (CollUtil.isEmpty(signInList)) {
            return new HashMap<>();
        }
        return signInList.stream().collect(Collectors.toMap(ReturnPlayerSignIn::getDay, x -> x));
    }

    /**
     * 根据 playerUuid 查询
     *
     * @param returnPlayerTimeId 回归id
     * @param playerUuid         玩家uuid
     * @param day                天
     * @return ReturnPlayerSignIn
     */
    public Optional<ReturnPlayerSignIn> findByPlayerUuid(Integer returnPlayerTimeId, UUID playerUuid, Integer day) {
        Db<ReturnPlayerSignIn> use = Db.use(ReturnPlayerSignIn.class);
        use.where().eq(ReturnPlayerSignIn::getPlayerUuid, playerUuid)
                .eq(ReturnPlayerSignIn::getReturnPlayerTimeId, returnPlayerTimeId)
                .eq(ReturnPlayerSignIn::getDay, day);
        return use.execution().selectOne();
    }

    /**
     * 查询全部
     *
     * @return list
     */
    public List<ReturnPlayerSignIn> findAll() {
        return Db.use(ReturnPlayerSignIn.class).execution().list();
    }


}
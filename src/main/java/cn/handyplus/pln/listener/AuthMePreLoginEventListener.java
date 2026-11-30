package cn.handyplus.pln.listener;

import cn.handyplus.lib.annotation.HandyListener;
import fr.xephi.authme.api.v3.AuthMeApi;
import fr.xephi.authme.events.AuthMeAsyncPreLoginEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * AuthMe 登录前置事件
 * <p>
 * AuthMe 登录成功后会刷新 lastLogin，故在此提前缓存上一次登录时间，供兼容历史玩家使用
 *
 * @author handy
 */
@HandyListener
public class AuthMePreLoginEventListener implements Listener {

    private static final Map<String, Instant> LAST_LOGIN_CACHE = new ConcurrentHashMap<>();

    /**
     * 缓存上一次登录时间
     *
     * @param event 事件
     */
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPreLogin(AuthMeAsyncPreLoginEvent event) {
        Player player = event.getPlayer();
        Instant lastLoginTime = AuthMeApi.getInstance().getLastLoginTime(player.getName());
        if (lastLoginTime == null) {
            LAST_LOGIN_CACHE.remove(player.getName());
            return;
        }
        LAST_LOGIN_CACHE.put(player.getName(), lastLoginTime);
    }

    /**
     * 取出并移除上一次登录时间
     *
     * @param playerName 玩家名
     * @return 上一次登录时间
     */
    public static Instant takeLastLogin(String playerName) {
        return LAST_LOGIN_CACHE.remove(playerName);
    }

}
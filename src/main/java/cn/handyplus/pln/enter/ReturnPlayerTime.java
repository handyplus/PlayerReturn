package cn.handyplus.pln.enter;

import cn.handyplus.lib.annotation.TableField;
import cn.handyplus.lib.annotation.TableName;
import cn.handyplus.lib.db.IndexEnum;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.UUID;

/**
 * 回归玩家
 *
 * @author handy
 */
@Getter
@Setter
@TableName(value = "return_player_time", comment = "回归玩家")
public class ReturnPlayerTime {

    @TableField(value = "id", comment = "ID")
    private Integer id;

    @TableField(value = "player_name", comment = "玩家名称")
    private String playerName;

    @TableField(value = "player_uuid", comment = "玩家uuid", notNull = true, indexEnum = IndexEnum.INDEX)
    private UUID playerUuid;

    @TableField(value = "return_time", comment = "本次回归时间")
    private Date returnTime;

    @TableField(value = "day", comment = "回归天数")
    private Integer day;

    @TableField(value = "invitee_player_name", comment = "邀请玩家名称")
    private String inviteePlayerName;

    @TableField(value = "invitee_player_uuid", comment = "邀请玩家uuid")
    private UUID inviteePlayerUuid;

    @TableField(value = "number", comment = "积分")
    private Integer number;

    @TableField(value = "status", comment = "状态 true开启，false过期")
    private Boolean status;

}
package com.tty.ari.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@TableName("mute_list")
@Data
public class MutePlayer {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    @TableField(value = "player_uuid")
    private String playerUUID;
    @TableField(value = "operator")
    private String operator;
    @TableField(value = "start_time")
    private Long startTime;
    @TableField(value = "end_time")
    private Long endTime;
    @TableField(value = "reason")
    private String reason;
}
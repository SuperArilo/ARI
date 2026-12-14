package com.tty.ari.sql_version;

import com.tty.api.enumType.SQLType;
import com.tty.ari.Migration;
import com.tty.ari.enumType.SqlTable;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class V8AddMuteTable implements Migration {

    @Override
    public int getVersion() {
        return 8;
    }

    @Override
    public String getDescription() {
        return "add mute_list table";
    }

    @Override
    public void migrate(Connection conn, SQLType sqlType, String tablePrefix) throws SQLException {
        String sql = SqlTable.MUTE_LIST.getSql(tablePrefix, sqlType);
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
    }

}
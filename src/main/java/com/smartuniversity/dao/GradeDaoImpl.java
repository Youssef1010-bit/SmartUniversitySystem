
package com.smartuniversity.dao;

import com.smartuniversity.database.DBConnection;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

public class GradeDaoImpl implements GradeDao {

    @Override
    public boolean saveGrade(int enrollmentId, BigDecimal grade, String remarks) {

        String sql = "{call dbo.sp_SaveGrade(?, ?, ?)}";

        try (Connection connection = DBConnection.getConnection();
             CallableStatement statement = connection.prepareCall(sql)) {

            statement.setInt(1, enrollmentId);
            statement.setBigDecimal(2, grade);
            statement.setString(3, remarks);

            statement.execute();

            return true;

        } catch (SQLException e) {
            System.out.println("Saving Grade Failed!");
            System.out.println(e.getMessage());
            return false;
        }
    }
}

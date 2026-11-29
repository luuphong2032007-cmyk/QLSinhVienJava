package qlsv;
import java.sql.*;
public class DB {
    // Chỉnh instance, cổng, username/password theo máy bạn.
    private static final String URL="jdbc:sqlserver://localhost:1433;databaseName=QLSinhVien;encrypt=true;trustServerCertificate=true";
    private static final String USER="sa", PASS="123456";
    public static Connection get(){try{return DriverManager.getConnection(URL,USER,PASS);}catch(SQLException e){throw new RuntimeException("Không kết nối SQL Server: "+e.getMessage(),e);}}
}

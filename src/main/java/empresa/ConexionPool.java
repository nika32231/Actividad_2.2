package empresa;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public class ConexionPool {
    private static HikariDataSource ds;

    static {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mysql://localhost:3306/empresa");
        config.setUsername("root");
        config.setPassword("root123");

        // Pool sizing and behavior
        config.setMaximumPoolSize(5);    // Máximo de conexiones
        config.setMinimumIdle(2);        // Conexiones mínimas en espera
        config.setIdleTimeout(30000);    // Tiempo de espera de inactividad en ms
        config.setPoolName("HikariPool-Empresa");

        ds = new HikariDataSource(config);
    }

    private ConexionPool() {
        // Constructor privado para evitar instanciación
    }

    public static Connection getConnection() throws SQLException {
        return ds.getConnection();
    }

    public static void closeDataSource() {
        if (ds != null && !ds.isClosed()) {
            ds.close();
        }
    }
}
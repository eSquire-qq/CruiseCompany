package com.example.cruisecompany.database;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

public class DBCPDataSource {

    private static final Logger logger = LoggerFactory.getLogger(DBCPDataSource.class);

    private final HikariDataSource dataSource;

    private static final DBCPDataSource dbcp;

    static {
        try {
            dbcp = new DBCPDataSource();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public Connection getConnection() throws SQLException {
        try {
            return dataSource.getConnection();
        } catch (SQLException e) {
            logger.info("Connection successfully");
            return dataSource.getConnection();
        }

    }

    public static DBCPDataSource getInstance(){
        return dbcp;
    }

    private DBCPDataSource() throws ClassNotFoundException {
        HikariConfig config = new HikariConfig(loadProperties());
        dataSource = new HikariDataSource(config);
    }

    /**
     * Reads DBConnect.properties from the classpath and applies environment variable overrides.
     * Credentials are never stored in the repository: the password comes only from DB_PASSWORD.
     */
    private static Properties loadProperties() {
        Properties props = new Properties();
        try (InputStream in = DBCPDataSource.class.getClassLoader().getResourceAsStream("DBConnect.properties")) {
            if (in == null) {
                throw new IllegalStateException("DBConnect.properties not found on the classpath");
            }
            props.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Cannot read DBConnect.properties", e);
        }

        override(props, "dataSource.user", "DB_USER");
        override(props, "dataSource.password", "DB_PASSWORD");
        override(props, "dataSource.databaseName", "DB_NAME");
        override(props, "dataSource.serverName", "DB_HOST");
        override(props, "dataSource.portNumber", "DB_PORT");

        if (!props.containsKey("dataSource.password")) {
            logger.warn("DB_PASSWORD is not set, connecting to the database without a password");
        }
        return props;
    }

    private static void override(Properties props, String key, String envVariable) {
        String value = System.getenv(envVariable);
        if (value != null && !value.isEmpty()) {
            props.setProperty(key, value);
        }
    }

}

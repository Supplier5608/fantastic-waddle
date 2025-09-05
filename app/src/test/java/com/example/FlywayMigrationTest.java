package com.example;

import javax.sql.DataSource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.flywaydb.core.Flyway;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@ActiveProfiles("test")
public class FlywayMigrationTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private DataSource dataSource;

    @Test
    void migrationsHaveBeenApplied() {
        // Debug: Print all tables in the schema
        jdbcTemplate.query(
            "SELECT table_name FROM information_schema.tables WHERE table_schema = 'PUBLIC'",
            (rs, rowNum) -> {
                System.out.println("Found table: " + rs.getString(1));
                return null;
            }
        );

        // Check if users table exists and has the expected columns
        Integer count = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM information_schema.tables WHERE table_schema = 'PUBLIC' AND table_name = 'USERS'",
            Integer.class
        );
        assertTrue(count == 1, "Users table should exist");

        // Verify columns exist
        count = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM information_schema.columns WHERE table_schema = 'PUBLIC' AND table_name = 'USERS' " +
            "AND column_name IN ('ID', 'USERNAME', 'EMAIL', 'PASSWORD_HASH', 'ROLE', 'IS_BLOCKED', 'CREATED_AT')",
            Integer.class
        );
        assertEquals(7, count, "Users table should have all expected columns");
    }

    @Test 
    void testDataHasBeenLoaded() {
        Integer userCount = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM users WHERE username = 'admin'",
            Integer.class
        );
        assertEquals(1, userCount, "Test admin user should exist");
    }
}

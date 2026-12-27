package com.ibm.security.appscan.altoromutual.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * SecNode secret scanner test, 27 Dec 2026: the password is made up and opens nothing.
 */
public class BackupUtil {

	private static final String BACKUP_DB_URL = "jdbc:derby://localhost:1527/altorobackup";
	private static final String BACKUP_DB_PASSWORD = "Vt4mD9YDe7ets21XT9H1zK2o";

	public static Connection connect() throws SQLException {
		return DriverManager.getConnection(BACKUP_DB_URL, "backup", BACKUP_DB_PASSWORD);
	}
}

package com.sistemahospitalario.util;

import com.sistemahospitalario.database.DatabaseInitializer;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class DatabaseInitializerListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("Inicializando la aplicación...");
        DatabaseInitializer.initialize();
        System.out.println("Aplicación iniciada correctamente.");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("Aplicación detenida.");
    }
}


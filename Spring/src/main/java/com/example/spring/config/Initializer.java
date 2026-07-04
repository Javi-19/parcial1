package com.example.spring.config;

import com.example.spring.servlets.MeasurementServlet;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRegistration;
import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.ContextLoaderListener;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;

public class Initializer implements WebApplicationInitializer {

    @Override
    public void onStartup(ServletContext servletContext) throws ServletException {

        AnnotationConfigWebApplicationContext context = new AnnotationConfigWebApplicationContext();
        context.register(AppConfiguration.class);

        servletContext.addListener(new ContextLoaderListener(context));

        // Registrar tu servlet manualmente (porque @WebServlet no se escanea aquí)
        ServletRegistration.Dynamic measurementServlet =
                servletContext.addServlet("measurementServlet", new MeasurementServlet());

        measurementServlet.addMapping("/measurements");
        measurementServlet.setLoadOnStartup(1);
    }
}
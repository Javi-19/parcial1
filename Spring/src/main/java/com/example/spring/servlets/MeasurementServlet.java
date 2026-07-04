package com.example.spring.servlets;

import com.example.spring.model.Measurement;
import com.example.spring.services.MeasurementService;
import com.example.spring.views.MeasurementView;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.ApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import java.io.IOException;
import java.util.List;

public class MeasurementServlet extends HttpServlet {
    private MeasurementService service;
    private MeasurementView view;

    @Override
    public void init() throws ServletException {
        ApplicationContext context =
                WebApplicationContextUtils.getRequiredWebApplicationContext(getServletContext());
        service = context.getBean(MeasurementService.class);
        view = new MeasurementView();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        List<Measurement> measurements = service.getMeasurement();

        String success = req.getParameter("success"); // "true" / "false" / null

        StringBuilder builder = new StringBuilder();
        builder.append("<html><head></head><body>");

        if ("true".equals(success)) {
            builder.append("<div class=\"message\">Measurement added successfully</div>");
        } else if ("false".equals(success)) {
            builder.append("<div class=\"message\">Error adding measurement</div>");
        }

        builder.append("<a href=\"/auth/login\" class=\"logout\">Cerrar sesión</a>");
        builder.append("<h1>List of Measurements</h1>");
        builder.append("<div class=\"table-container\">");
        builder.append(view.listMeasurements(measurements));
        builder.append("</div>");
        builder.append("<div class=\"form-container\">");
        builder.append(view.createMeasurementForm());
        builder.append("</div>");
        builder.append("</body></html>");

        resp.setContentType("text/html");
        resp.getWriter().println(builder.toString());
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            Long timestamp = Long.valueOf(req.getParameter("timestamp"));
            double value = Double.parseDouble(req.getParameter("value"));
            int deviceId = Integer.parseInt(req.getParameter("deviceId"));

            service.addMeasurement(id, timestamp, value, deviceId);
            resp.sendRedirect(req.getContextPath() + "/measurements?success=true");
        } catch (Exception e) {
            resp.sendRedirect(req.getContextPath() + "/measurements?success=false");
        }
    }
}
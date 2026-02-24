package com.example.spring.servlets;

import com.example.spring.model.Measurement;
import com.example.spring.services.MeasurementService;
import com.example.spring.views.MeasurementView;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.ApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import java.io.IOException;
import java.util.List;

@WebServlet("/Measurement")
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
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Measurement> measurements = service.getMeasurement();
        StringBuilder builder = new StringBuilder();
        builder.append("<html>");
        builder.append("<head>");
        builder.append("</head>");
        builder.append("<body>");
        builder.append("<div id=\"successBox\" class=\"message\"> Measurement agregada exitosamente</div>");
        builder.append("<a href=\"/auth/login\" class=\"logout\">Cerrar sesión</a>");
        builder.append("<h1>Lista de Measurements</h1>");
        builder.append("<div class=\"table-container\">");
        builder.append(view.listMeasurements(measurements));
        builder.append("</div>");
        builder.append("<div class=\"form-container\">");
        builder.append(view.createMeasurementForm());
        builder.append("</div>");
        builder.append("</body>");
        builder.append("</html>");

        resp.setContentType("text/html");
        resp.getWriter().println(builder.toString());

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Long timestamp = Long.valueOf(req.getParameter("timestamp"));
        double value = Double.parseDouble(req.getParameter("value"));
        int deviceId = Integer.parseInt(req.getParameter("device id"));
        resp.setStatus(HttpServletResponse.SC_SEE_OTHER);
        try {
            service.addMeasurement(id, timestamp, value, deviceId);
            resp.setHeader("Location", req.getContextPath() + "/measurements?success=true");
        } catch (Exception e) {
            resp.setHeader("Location", req.getContextPath() + "/measurements?success=false");
        }


    }
}

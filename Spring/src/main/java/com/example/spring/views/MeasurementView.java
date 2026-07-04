package com.example.spring.views;

import com.example.spring.model.Measurement;
import java.util.List;

public class MeasurementView {

    public String listMeasurements(List<Measurement> measurements) {
        StringBuilder builder = new StringBuilder();

        builder.append("<table class=\"simple-table\">");
        builder.append("<thead><tr>");
        builder.append("<th>ID</th>");
        builder.append("<th>Timestamp</th>");
        builder.append("<th>Value</th>");
        builder.append("<th>Device ID</th>");
        builder.append("</tr></thead>");
        builder.append("<tbody>");

        for (Measurement m : measurements) {
            builder.append("<tr>");
            builder.append("<td>").append(m.getId()).append("</td>");
            builder.append("<td>").append(m.getTimestamp()).append("</td>");
            builder.append("<td>").append(m.getValue()).append("</td>");
            builder.append("<td>").append(m.getDeviceId()).append("</td>");
            builder.append("</tr>");
        }

        builder.append("</tbody></table>");
        return builder.toString();
    }

    public String createMeasurementForm() {
        return """
            <form method="post" action="/measurements">
              <label>ID:</label><input name="id" type="number" required><br>
              <label>Timestamp:</label><input name="timestamp" type="number" required><br>
              <label>Value:</label><input name="value" type="number" step="0.01" required><br>
              <label>Device ID:</label><input name="deviceId" type="number" required><br>
              <button type="submit">Add</button>
            </form>
            """;
    }
}
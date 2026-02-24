package com.example.spring.views;

import com.example.spring.model.Measurement;

import java.util.List;
import java.util.stream.Collectors;

public class MeasurementView {
    public String listMeasurements(List<Measurement> measurements) {
        StringBuilder builder = new StringBuilder();

        builder.append("<table class=\"simple-table\">");
        builder.append("<theader>");
        builder.append("<tr>");
        builder.append("<th> ID </th>");
        builder.append("<th> TimesTamp </th>");
        builder.append("<th> Value </th>");
        builder.append("<th> Device ID </th>");

        builder.append("</tr>");
        builder.append("</theader>");
        builder.append("<tbody>");
        for (Measurement measurement1 : measurements) {
            builder.append("<tr>");
            builder.append("<td>" + measurement1.getId() + "</td>");
            builder.append("<td>" + measurement1.getTimestamp() + "</td>");
            builder.append("<td>" + measurement1.getValue() + "</td>");
            builder.append("<td>" + measurement1.getDeviceId().stream().map(m -> m.getDeviceId()).collect(Collectors.joining(", "))
                    + "</td>");
            builder.append("</tr>");
        }
        builder.append("</tbody>");
        builder.append("</table>");

        return builder.toString();
    }

    public String createMeasurementForm() {
        return "";
    }
}

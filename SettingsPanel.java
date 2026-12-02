package es.dam.advent;

import com.intellij.openapi.options.Configurable;
import com.intellij.openapi.options.ConfigurationException;
import javax.swing.*;
import java.awt.*;
import java.net.URI;

public final class SettingsPanel implements Configurable {
    private JTextField field;
    public String getDisplayName() { return "Advent of Code DAM"; }
    public JComponent createComponent() {
        JPanel panel = new JPanel(new BorderLayout(8,8));
        field = new JTextField(CalendarSettings.get().getState().url);
        JPanel row = new JPanel(new BorderLayout(8,8));
        row.add(new JLabel("URL HTTPS del calendario:"), BorderLayout.WEST);
        row.add(field, BorderLayout.CENTER);
        panel.add(row, BorderLayout.NORTH);
        return panel;
    }
    public boolean isModified() { return field != null && !field.getText().trim().equals(CalendarSettings.get().getState().url); }
    public void apply() throws ConfigurationException {
        try {
            URI uri = URI.create(field.getText().trim());
            if (!"https".equalsIgnoreCase(uri.getScheme()) || uri.getHost()==null || uri.getUserInfo()!=null) throw new IllegalArgumentException();
            CalendarSettings.get().getState().url = uri.toString();
        } catch (IllegalArgumentException ex) { throw new ConfigurationException("Introduce una URL HTTPS válida."); }
    }
    public void reset() { if(field!=null) field.setText(CalendarSettings.get().getState().url); }
    public void disposeUIResources() { field=null; }
}

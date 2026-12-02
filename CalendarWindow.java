package es.dam.advent;

import com.intellij.ide.BrowserUtil;
import com.intellij.openapi.application.WriteAction;
import com.intellij.openapi.fileEditor.FileEditorManager;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.ui.Messages;
import com.intellij.openapi.vfs.*;
import com.intellij.openapi.wm.*;
import com.intellij.ui.content.Content;
import com.intellij.ui.content.ContentFactory;
import com.intellij.ui.jcef.*;
import org.jetbrains.annotations.NotNull;
import javax.swing.*;
import java.awt.*;
import java.time.*;
import java.nio.charset.StandardCharsets;

public final class CalendarWindow implements ToolWindowFactory {
    private static final ZoneId MADRID = ZoneId.of("Europe/Madrid");
    @Override public void createToolWindowContent(@NotNull Project project, @NotNull ToolWindow window) {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton reload = new JButton("Actualizar");
        JButton external = new JButton("Abrir web");
        JButton create = new JButton("Crear ejercicio Java");
        toolbar.add(reload); toolbar.add(external); toolbar.add(create);
        panel.add(toolbar, BorderLayout.NORTH);
        external.addActionListener(e -> BrowserUtil.browse(CalendarSettings.get().getState().url));
        create.addActionListener(e -> createExercise(project));
        Content content = ContentFactory.getInstance().createContent(panel, "Calendario", false);
        if (JBCefApp.isSupported()) {
            JBCefBrowser browser = new JBCefBrowser(CalendarSettings.get().getState().url);
            panel.add(browser.getComponent(), BorderLayout.CENTER);
            reload.addActionListener(e -> browser.loadURL(CalendarSettings.get().getState().url));
            content.setDisposer(browser);
        } else {
            panel.add(new JLabel("JCEF no disponible. Usa Abrir web.", SwingConstants.CENTER), BorderLayout.CENTER);
            reload.setEnabled(false);
        }
        window.getContentManager().addContent(content);
    }
    private static void createExercise(Project project) {
        LocalDate now = LocalDate.now(MADRID);
        int year = 2026;
        int max = now.getYear()>year ? 24 : now.getYear()<year || now.getMonthValue()<12 ? 0 : Math.min(24,now.getDayOfMonth());
        if(max==0) { Messages.showInfoMessage(project,"Todavía no hay retos disponibles.","Advent DAM"); return; }
        String[] days = new String[max];
        for(int i=0;i<max;i++) days[i]=String.format("%02d",i+1);
        String day = (String) JOptionPane.showInputDialog(null,"Selecciona un día disponible (edición 2026)","Crear ejercicio",JOptionPane.PLAIN_MESSAGE,null,days,days[max-1]);
        if(day==null) return;
        String base = project.getBasePath();
        if(base==null) { Messages.showErrorDialog(project,"Abre primero un proyecto Java.","Advent DAM"); return; }
        VirtualFile root = LocalFileSystem.getInstance().refreshAndFindFileByPath(base);
        if(root==null) return;
        VirtualFile[] result = new VirtualFile[1];
        try {
            WriteAction.runAndWait(() -> {
                VirtualFile src = root.findChild("src");
                if(src==null) src=root.createChildDirectory(CalendarWindow.class,"src");
                VirtualFile folder=src.findChild("dia"+day);
                if(folder==null) folder=src.createChildDirectory(CalendarWindow.class,"dia"+day);
                VirtualFile file=folder.findChild("Main.java");
                if(file==null) {
                    file=folder.createChildData(CalendarWindow.class,"Main.java");
                    String code="package dia"+day+";\n\npublic class Main {\n    public static void main(String[] args) {\n        // Escribe aquí tu solución.\n    }\n}\n";
                    file.setBinaryContent(code.getBytes(StandardCharsets.UTF_8));
                }
                result[0]=file;
            });
            FileEditorManager.getInstance(project).openFile(result[0],true);
        } catch(Exception ex) { Messages.showErrorDialog(project,"No se pudo crear el ejercicio: "+ex.getMessage(),"Advent DAM"); }
    }
}

package es.dam.advent;

import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.components.*;
import org.jetbrains.annotations.NotNull;

@State(name="AdventDamSettings", storages=@Storage("advent-dam.xml"))
public final class CalendarSettings implements PersistentStateComponent<CalendarSettings.Data> {
    public static final String DEFAULT_URL = "https://profe-saraberezo.github.io/-Advent-of-Code-1.-DAM-26-27/";
    public static class Data { public String url = DEFAULT_URL; }
    private Data data = new Data();
    public static CalendarSettings get() { return ApplicationManager.getApplication().getService(CalendarSettings.class); }
    @Override public Data getState() { return data; }
    @Override public void loadState(@NotNull Data state) { data = state; }
}

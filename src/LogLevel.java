public enum LogLevel {
    CRITICAL("Крітичний"),
    ERROR("Помилковий"),
    WARNING("Потребує уваги"),
    INFO("Інформаційний"),
    DEBUG("Відладочний");

    private final String ukrainianName;

    LogLevel(String ukrainianName) {
        this.ukrainianName = ukrainianName;
    }

    public String getUkrainianName() {
        return ukrainianName;
    }

    public String getEnglishKeyword() {
        return "[" + this.name() + "]";
    }

    public static LogLevel fromUkrainianName(String name) {
        for (LogLevel level : values()) {
            if (level.ukrainianName.equalsIgnoreCase(name)) {
                return level;
            }
        }
        throw new IllegalArgumentException("Невідомий рівень логування: " + name);
    }
}
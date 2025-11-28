import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.List;

class Watch {
    private ZonedDateTime currentTime;
    private int numOfZone;
    private final List<String> zones = Arrays.asList("America/New_York", "Asia/Vladivostok", "Europe/Moscow");

    public Watch() {
        numOfZone = 0;
        ZoneId zone = ZoneId.of(zones.get(numOfZone));
        LocalDateTime dateTime = LocalDateTime.of(2021, 1, 26, 0, 0);
        currentTime = ZonedDateTime.of(dateTime, zone);
    }

    public void changeTimeZone() {
        numOfZone = (numOfZone + 1) % zones.size();
        ZoneId newZone = ZoneId.of(zones.get(numOfZone));
        // смените временную зону (время должно остаться прежним)
        currentTime = currentTime.withZoneSameLocal(newZone);
    }

    public void addTenHours() {
        // увеличьте текущее время на 10 часов
        currentTime = currentTime.plusHours(10);
    }

    public void addHour() {
        // увеличьте текущее время на 1 час
        currentTime = currentTime.plusHours(1);
    }

    public void addTenMinutes() {
        // увеличьте текущее время на 10 минут
        currentTime = currentTime.plusMinutes(10);
    }

    public void addMinute() {
        // увеличьте текущее время на 1 минуту
        currentTime = currentTime.plusMinutes(1);
    }

    public ZonedDateTime getCurrentTime() {
        // верните текущее время
        return currentTime;
    }
}

class Practicum3 {
    public static void main(String[] args) {
        Watch watch = new Watch();

        // настройка часов
        // Начальное время: 2021-01-26T00:00 в America/New_York

        // Нам нужно получить 18:26 в Europe/Moscow
        // Сначала переключимся на московскую зону
        watch.changeTimeZone(); // Asia/Vladivostok
        watch.changeTimeZone(); // Europe/Moscow

        // Теперь добавим 18 часов и 26 минут
        watch.addTenHours(); // +10 часов = 10:00
        watch.addHour();     // +1 час = 11:00
        watch.addHour();     // +1 час = 12:00  
        watch.addHour();     // +1 час = 13:00
        watch.addHour();     // +1 час = 14:00
        watch.addHour();     // +1 час = 15:00
        watch.addHour();     // +1 час = 16:00
        watch.addHour();     // +1 час = 17:00
        watch.addHour();     // +1 час = 18:00

        // Добавим 26 минут
        watch.addTenMinutes(); // +10 = 18:10
        watch.addTenMinutes(); // +10 = 18:20
        watch.addMinute();     // +1 = 18:21
        watch.addMinute();     // +1 = 18:22
        watch.addMinute();     // +1 = 18:23
        watch.addMinute();     // +1 = 18:24
        watch.addMinute();     // +1 = 18:25
        watch.addMinute();     // +1 = 18:26

        System.out.println(watch.getCurrentTime());
    }
}
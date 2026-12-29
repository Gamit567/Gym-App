package GYM.Backend.config;

import GYM.Backend.Service.ClassesService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
@Profile("!test")
public class SeedClasses implements CommandLineRunner {

    private static final long HOUR = 60L * 60 * 1000;
    private static final long DAY = 24 * HOUR;

    private final ClassesService classesService;

    public SeedClasses(ClassesService classesService) {
        this.classesService = classesService;
    }

    @Override
    public void run(String... args) {
        if (!classesService.findAll().isEmpty()) {
            return; // already seeded (matters with a file database)
        }

        long now = System.currentTimeMillis();

        classesService.createClass("Yoga",  new Date(now + DAY + 9 * HOUR),  15);
        classesService.createClass("Spin",  new Date(now + DAY + 18 * HOUR), 20);
        classesService.createClass("HIIT",  new Date(now + 2 * DAY + 7 * HOUR), 12);
        classesService.createClass("Pilates", new Date(now + 3 * DAY + 12 * HOUR), 10);
        classesService.createClass("Boxing", new Date(now + 4 * DAY + 19 * HOUR), 16);
    }
}
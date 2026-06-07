package ru.yandex.practicum.gym;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.*;

public class TimetableTest {

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSessionOnMonday = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession singleTrainingSessionOnFriday = new TrainingSession(group, coach,
                DayOfWeek.FRIDAY, new TimeOfDay(13, 0));
        timetable.addNewTrainingSession(singleTrainingSessionOnMonday);
        timetable.addNewTrainingSession(singleTrainingSessionOnFriday);

        //Проверить, что за понедельник вернулось одно занятие
        assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size());
        //Проверить, что за вторник не вернулось занятий
        assertNull(timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY));
        //Проверить, что за пятницу вернулось одно занятие
        assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.FRIDAY).size());
    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));
        TrainingSession wednesdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.WEDNESDAY, new TimeOfDay(11, 30));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);
        timetable.addNewTrainingSession(wednesdayChildTrainingSession);

        TimeOfDay timeOfDay13_00 = new TimeOfDay(13, 0);
        TimeOfDay timeOfDay20_00 = new TimeOfDay(20, 0);
        TimeOfDay timeOfDay11_30 = new TimeOfDay(11,30);

        // Проверить, что за понедельник вернулось одно занятие
        assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size());
        // Проверить, что за четверг вернулось два занятия в правильном порядке: сначала в 13:00, потом в 20:00
        NavigableSet<TimeOfDay> timeOfthursdaySet = timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY)
                .navigableKeySet();
        assertEquals(timeOfDay13_00, timeOfthursdaySet.first());
        assertEquals(timeOfDay20_00, timeOfthursdaySet.last());
        // Проверить, что за вторник не вернулось занятий
        assertNull(timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY));
        // проверить, что в среду занятие в 11:30
        NavigableSet<TimeOfDay> timeOfWednesdaySet = timetable.getTrainingSessionsForDay(DayOfWeek.WEDNESDAY)
                .navigableKeySet();
        assertEquals(timeOfDay11_30, timeOfWednesdaySet.first());
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group childGroup = new Group("Акробатика для детей", Age.CHILD, 60);
        Group adultGroup = new Group("Акробатика для взрослых", Age.ADULT, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(childGroup, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession mondayChildTrainingSession = new TrainingSession(childGroup, coach,
                DayOfWeek.MONDAY, new TimeOfDay(18, 0));
        TrainingSession mondayAduldTrainingSession = new TrainingSession(adultGroup, coach,
                DayOfWeek.MONDAY, new TimeOfDay(18, 0));

        timetable.addNewTrainingSession(singleTrainingSession);
        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(mondayAduldTrainingSession);

        TimeOfDay timeOfDay13_00 = new TimeOfDay(13, 0);
        TimeOfDay timeOfDay14_00 = new TimeOfDay(14, 0);
        TimeOfDay timeOfDay18_00 = new TimeOfDay(18, 0);

        //Проверить, что за понедельник в 13:00 вернулось одно занятие
        assertEquals(1, timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, timeOfDay13_00).size());
        //Проверить, что за понедельник в 14:00 не вернулось занятий
        assertNull(timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, timeOfDay14_00));
        // Проверить, что в понедельник в 18.00 вернулось 2 занятия
        assertEquals(2, timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, timeOfDay18_00).size());
    }

    @Test
    void testGetTrainingSessionCountForEachCoach() {
        Timetable timetable = new Timetable();

        Group childGroup = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coachVasiliy = new Coach("Васильев", "Николай", "Сергеевич");
        Coach coachPeter = new Coach("Сидоров", "Пётр", "Сергеевич");
        Coach coachIvan = new Coach("Васильев", "Иван", "Сергеевич");
        TrainingSession trainingSessionForVasiliy = new TrainingSession(childGroup, coachVasiliy,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession firstTrainingSessionForPeter = new TrainingSession(childGroup, coachPeter,
                DayOfWeek.TUESDAY, new TimeOfDay(13, 0));
        TrainingSession secondTrainingSessionForPeter = new TrainingSession(childGroup, coachPeter,
                DayOfWeek.WEDNESDAY, new TimeOfDay(10, 0));
        TrainingSession firstTrainingSessionForIvan = new TrainingSession(childGroup, coachIvan,
                DayOfWeek.WEDNESDAY, new TimeOfDay(13, 0));
        TrainingSession secondTrainingSessionForIvan = new TrainingSession(childGroup, coachIvan,
                DayOfWeek.THURSDAY, new TimeOfDay(14, 0));
        TrainingSession thirdTrainingSessionForIvan = new TrainingSession(childGroup, coachIvan,
                DayOfWeek.WEDNESDAY, new TimeOfDay(15, 30));

        timetable.addNewTrainingSession(trainingSessionForVasiliy);
        timetable.addNewTrainingSession(firstTrainingSessionForPeter);
        timetable.addNewTrainingSession(secondTrainingSessionForPeter);
        timetable.addNewTrainingSession(firstTrainingSessionForIvan);
        timetable.addNewTrainingSession(secondTrainingSessionForIvan);
        timetable.addNewTrainingSession(thirdTrainingSessionForIvan);

        List<Coach> listOfCoaches = new ArrayList<>();
        List<Integer> listOfTrainingSessionCount = new ArrayList<>();
        TreeMap<Coach, Integer> numberOfSessionsForEachCoach = timetable.getCountByCoaches();
        for (Map.Entry<Coach, Integer> entry: numberOfSessionsForEachCoach.entrySet()) {
            listOfCoaches.add(entry.getKey());
            listOfTrainingSessionCount.add(entry.getValue());
        }
        // Проверить, что тренеры отсортированы в правильном порядке
        assertEquals(coachIvan, listOfCoaches.getFirst());
        assertEquals(3, listOfTrainingSessionCount.getFirst());
        assertEquals(coachPeter, listOfCoaches.get(1));
        assertEquals(2, listOfTrainingSessionCount.get(1));
        assertEquals(coachVasiliy, listOfCoaches.get(2));
        assertEquals(1, listOfTrainingSessionCount.getLast());
    }
}

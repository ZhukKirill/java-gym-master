package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private HashMap<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable;

    public void addNewTrainingSession(TrainingSession trainingSession) {
        //сохраняем занятие в расписании
        if (timetable == null) timetable = new HashMap<>();
        if (!timetable.containsKey(trainingSession.getDayOfWeek())) {
            timetable.put(trainingSession.getDayOfWeek(), new TreeMap<>());
        }
        if (!timetable.get(trainingSession.getDayOfWeek()).containsKey(trainingSession.getTimeOfDay())) {
            timetable.get(trainingSession.getDayOfWeek()).put(trainingSession.getTimeOfDay(), new ArrayList<>());
        }
        timetable.get(trainingSession.getDayOfWeek()).get(trainingSession.getTimeOfDay()).add(trainingSession);
    }

    public TreeMap<TimeOfDay, List<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        //как реализовать, тоже непонятно, но сложность должна быть О(1)
        return timetable.get(dayOfWeek);
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        //как реализовать, тоже непонятно, но сложность должна быть О(1)
        return timetable.get(dayOfWeek).get(timeOfDay);
    }

    public HashMap<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> getTimetable() {
        return timetable;
    }

    public TreeMap<Coach, Integer> getCountByCoaches() {
        TreeMap<Coach, Integer> numberOfSessionsForEachCoach = new TreeMap<>();
        for (Map.Entry<DayOfWeek,TreeMap<TimeOfDay, List<TrainingSession>>> entry: timetable.
                entrySet()) {
            TreeMap<TimeOfDay, List<TrainingSession>> trainingSessionsOnTheCurrentDay = entry.getValue();
            for (List<TrainingSession> value: trainingSessionsOnTheCurrentDay.values()) {
                for (int i = 0; i < value.size(); i++) {
                    value.get(i).getCoach().setTrainingSessionCount(1);
                    numberOfSessionsForEachCoach.put(value.get(i).getCoach(), value.get(i).
                            getCoach().getTrainingSessionCount());
                }
            }
        }
        return numberOfSessionsForEachCoach;
    }
}

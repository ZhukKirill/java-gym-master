package ru.yandex.practicum.gym;

import java.util.Objects;

public class Coach implements Comparable<Coach> {

    //фамилия
    private String surname;
    //имя
    private String name;
    //отчество
    private String middleName;
    //количество тренировок в неделю
    private int trainingSessionCount = 0;

    public Coach(String surname, String name, String middleName) {
        this.surname = surname;
        this.name = name;
        this.middleName = middleName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Coach coach = (Coach) o;
        return Objects.equals(surname, coach.surname) && Objects.equals(name, coach.name) &&
                Objects.equals(middleName, coach.middleName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(surname, name, middleName);
    }

    public String getSurname() {
        return surname;
    }

    public String getName() {
        return name;
    }

    public String getMiddleName() {
        return middleName;
    }

    public int getTrainingSessionCount() {
        return trainingSessionCount;
    }

    public void setTrainingSessionCount(int trainingSessionCount) {
        this.trainingSessionCount = this.trainingSessionCount + trainingSessionCount;
    }

    @Override
    public int compareTo(Coach coach) {
        int countCompare = coach.getTrainingSessionCount() - trainingSessionCount;
        if (countCompare != 0) {
            return countCompare;
        }
        int surnameCompare = this.surname.compareTo(coach.surname);
        if (surnameCompare != 0) return surnameCompare;
        int nameCompare = this.name.compareTo(coach.name);
        if (nameCompare != 0) return nameCompare;
        return this.middleName.compareTo(coach.middleName);
    }
}

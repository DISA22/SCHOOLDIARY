package repository;

import domain.ScheduleAndGrade;
import domain.User;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

public class ScheduleAndGradeRepository {
    private final HashMap<LocalDate, ScheduleAndGrade> schedulesAndGrades = new HashMap<>();
    private final HashMap<User, ScheduleAndGrade> schedulesAndGradesByFio = new HashMap<>();

    public ScheduleAndGradeRepository() {
    }


    public void save(ScheduleAndGrade schedule) {
        schedulesAndGrades.put(schedule.getDate(),
                schedule);
    }


    public ScheduleAndGrade findByDate(LocalDate date) {
        final ScheduleAndGrade schedule = schedulesAndGrades.get(date);

        return schedule;
    }



}

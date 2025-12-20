package domain;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class ScheduleAndGrade implements Cloneable {
    private LocalDate date;

    private ArrayList<String> schedule;

    private String grade;

    private LocalDateTime createdAt;

    private LocalDateTime modifiedAt;

    @Override
    public ScheduleAndGrade clone() {
        try {
            return (ScheduleAndGrade) super.clone();
        } catch (CloneNotSupportedException e) {
            System.out.println("Не смогли склонировать");
            throw new RuntimeException(e);
        }
    }
}

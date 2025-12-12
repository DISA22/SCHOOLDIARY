package domain;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class ScheduleAndGrade {
    private LocalDate date;

    private ArrayList<String> schedule;

    private String grade;

    private LocalDateTime createdAt;

    private LocalDateTime modifiedAt;
}

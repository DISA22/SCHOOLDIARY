package UI;

import domain.Role;
import domain.ScheduleAndGrade;
import domain.User;
import service.AuthorizationService;
import service.RegistrationService;
import service.ScheduleAndGradeService;
import service.UserService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class ConsoleUI {
    private final Scanner sc = new Scanner(System.in);
    private final UserService userService;
    private final ScheduleAndGradeService scheduleAndGradeService;
    private final RegistrationService registrationService;
    private final AuthorizationService authorizationService;

    public ConsoleUI(UserService userService, ScheduleAndGradeService scheduleAndGradeService, RegistrationService registrationService, AuthorizationService authorizationService) {
        this.userService = userService;
        this.scheduleAndGradeService = scheduleAndGradeService;
        this.registrationService = registrationService;
        this.authorizationService = authorizationService;
    }

    public void start() {
        System.out.println("### Школьный дневник ###");

        while (true) {
            printSignUpMenu();

            final var userChoice = sc.nextLine().trim();

            try {
                switch (userChoice) {
                    case "1" -> registration();
                    case "2" -> authorization();
                    case "0" -> {
                        System.out.println("Хорошего время препровождения");
                        return;
                    }
                    default -> {
                        System.out.println("Неверный выбор. Попробуй снова");
                    }
                }
            } catch (RuntimeException e) {
                System.err.println("Ошибка: " + e.getMessage());
            }
            System.out.println("\n Нажмите Enter для продолжения");
            sc.nextLine();
        }
    }

    private void authorization() {
        System.out.println("Введите логин: ");
        String login = sc.nextLine();

        System.out.println("Введите пароль: ");
        String password = sc.nextLine();

        boolean user = authorizationService.authorization(login, password);
        User users = userService.getUser(login);

        if (user) {
            System.out.println("Добро пожаловать " + users.getFio());
            if (users.getRole() == Role.TEACHER) {
                printMenuForTeacher();
                final var userChoice = sc.nextLine().trim();
                try {
                    switch (userChoice) {
                        case "1" -> makeASchedule();
                        case "2" -> viewASchedule();
                        case "3" -> putMark();
                        case "4" -> viewMark();
                        case "0" -> {
                            System.out.println("Хорошего время препровождения");
                            return;
                        }
                        default -> {
                            System.out.println("Неверный выбор. Попробуй снова");
                        }
                    }
                } catch (RuntimeException e) {
                    System.err.println("Ошибка: " + e.getMessage());
                }

            } else {
                printMenuForStudent();
                final var userChoice = sc.nextLine().trim();
                try {
                    switch (userChoice) {
                        case "1" -> viewASchedule();
                        case "2" -> viewMark();
                        case "0" -> {
                            System.out.println("Хорошего время препровождения");
                            return;
                        }
                        default -> {
                            System.out.println("Неверный выбор. Попробуй снова");
                        }
                    }
                } catch (RuntimeException e) {
                    System.err.println("Ошибка: " + e.getMessage());
                }
            }
        } else System.out.println("Неверный логин или пароль попробуйте снова");
    }

    private void viewMark() {
    }

    private void putMark() {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        System.out.println("Введите дату: ");
        LocalDate date = LocalDate.parse(sc.nextLine().trim(), format);

        ScheduleAndGrade schedule = scheduleAndGradeService.getScheduleByDate(date);

        System.out.println("Введите фио студента");
        String fio = sc.nextLine().trim();

        System.out.println("Введите предмет");
        String lesson = sc.nextLine().trim();

        String mark = "";

        for (int i = 0; i < schedule.getSchedule().size() - 1; i++) {
            if (lesson.equals(schedule.getSchedule().get(i))) {
                System.out.println("Поставьте оценку: ");
                mark = sc.nextLine().trim();
                schedule.getSchedule().set(i, lesson + " " + mark);


            }
        }

    }

    private void viewASchedule() {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        System.out.println("Введите дату: ");
        LocalDate date = LocalDate.parse(sc.nextLine().trim(), format);

        ScheduleAndGrade schedule = scheduleAndGradeService.getScheduleByDate(date);

        System.out.println(schedule.getDate());
        System.out.println("Расписание: ");
        for (int i = 0; i <= schedule.getSchedule().size() - 1; i++) {
            System.out.println((i + 1) + ":" + schedule.getSchedule().get(i));
        }
    }

    private void makeASchedule() {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        System.out.println("Выберите дату на которое хотите составить расписание: ");
        LocalDate date = LocalDate.parse(sc.nextLine().trim(), format);

        System.out.println("Введите предметы");
        ArrayList<String> content = new ArrayList<>();

        while (content.size() <= 5) {
            content.add(sc.nextLine());
        }

        ScheduleAndGrade schedule = scheduleAndGradeService.saveDoc(date, content, "");

        System.out.println("Дата: " + schedule.getDate());
        System.out.println("Расписание: ");
        for (int i = 0; i <= content.size() - 1; i++) {
            System.out.println((i + 1) + ":" + content.get(i));
        }

    }

    private void printMenuForStudent() {
        System.out.println("Меню дневника");
        System.out.println("1. Посмотреть расписание");
        System.out.println("2. Посмотреть оценки");
    }

    private void printMenuForTeacher() {
        System.out.println("Меню дневника");
        System.out.println("1. Написать расписание на день");
        System.out.println("2. Посмотреть расписание");
        System.out.println("3. Поставить оценку");
        System.out.println("4. Посмотреть оценки");
    }

    private void registration() {
        System.out.println("Введите логин: ");
        String login = sc.nextLine();

        System.out.println("Введите пароль: ");
        String password = sc.nextLine();

        System.out.println("Введите ваше ФИО: ");
        String fio = sc.nextLine().trim();

        System.out.println("Выберите статус: ");
        System.out.println("1. Преподаватель ");
        System.out.println("2. Студент ");
        System.out.println("0. Выход");

        final var userChoice = sc.nextLine().trim();

        try {
            switch (userChoice) {
                case "1" ->
                        registrationService.registation(login, password, userService.saveUser(login, password, fio, Role.TEACHER));
                case "2" ->
                        registrationService.registation(login, password, userService.saveUser(login, password, fio, Role.STUDENT));
                case "0" -> {
                    System.out.println("Хорошего время препровождения");
                    return;
                }
                default -> {
                    System.out.println("Неверный выбор. Попробуй снова");
                }
            }
        } catch (RuntimeException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }

    }

    private void printSignUpMenu() {
        System.out.println("Выберите действие");
        System.out.println("1. Регистрация");
        System.out.println("2. Авторизация");
        System.out.println("0. Выход");
    }
}

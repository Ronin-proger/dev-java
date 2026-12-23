package com.example.schedule.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Timetable {

    private final Map<Integer, List<Lesson>> lessonsByDayIndex = new HashMap<>();

    public Timetable() {
        fill();
    }

//    public List<Lesson> getLessons(int dayIndex, boolean numerator) {
    public List<Lesson> getLessons(int dayIndex, Week week) {
        List<Lesson> dayLessons = lessonsByDayIndex.get(dayIndex);
        ArrayList<Lesson> result = new ArrayList<>();
        if (dayLessons == null) {
            return result;
        }

        for (int i = 0; i < dayLessons.size(); i++) {
            Lesson lesson = dayLessons.get(i);
//            if (lesson.matchesWeek(numerator)) {
            if (lesson.matchesWeek(week)) {
                result.add(lesson);
            }
        }
        return result;
    }

    private void put(int day, Lesson lesson) {
        List<Lesson> list = lessonsByDayIndex.get(day);
        if (list == null) {
            list = new ArrayList<>();
            lessonsByDayIndex.put(day, list);
        }
        list.add(lesson);
    }

    private void fill() {
        put(0, new Lesson("3 пара 12:30–14:00",
                "Дискретная математика: математическая логика и теория графов (пр.)",
                "504/Г", "Полякова О.Р.", Week.NUMERATOR));
        put(0, new Lesson("4 пара 15:00–16:30",
                "Объектно-ориентированное программирование (пр.)",
                "330-5*/С", "Букунов С.В.", Week.NUMERATOR));
        put(0, new Lesson("4 пара 15:00–16:30",
                "Экология (лаб.)", "506/Г",
                "Самодолова О.А., Самодолов А.П.",
                Week.DENOMINATOR));
        put(0, new Lesson("5 пара 16:45–18:15",
                "Дискретная математика: математическая логика и теория графов (пр.)",
                "406/С", "Полякова О.Р.", Week.DENOMINATOR));

        put(1, new Lesson("4 пара 15:00–16:30",
                "Техническая механика (л.)", "501/С",
                "Алейник В.И.", Week.NUMERATOR));
        put(1, new Lesson("5 пара 16:45–18:15",
                "Дифференциальные уравнения (л.)", "701/С",
                "Караказьян С.А.", Week.NUMERATOR));

        put(2, new Lesson("2 пара 10:45–12:15",
                "Объектно-ориентированное программирование (л.)",
                "501/С", "Букунов С.В.", Week.NUMERATOR));
        put(2, new Lesson("3 пара 12:30–14:00",
                "Дифференциальные уравнения (пр.)", "402/С",
                "Караказьян С.А.", Week.NUMERATOR));
        put(2, new Lesson("4 пара 15:00–16:30",
                "Практика компьютерных вычислений в задачах механики (пр.)",
                "205-2*/С", "Бакусов П.А."));
        put(2, new Lesson("5 пара 16:45–18:15",
                "Дискретная математика: математическая логика и теория графов (пр.)",
                "410/С", "Полякова О.Р.", Week.DENOMINATOR));

        put(3, new Lesson("1 пара 09:00–10:30",
                "Архитектура ЭВМ и язык Ассемблера (пр.)",
                "228*/Г", "Москаленко Л.П."));
        put(3, new Lesson("2 пара 10:45–12:15",
                "Вычислительная математика и программирование в математических пакетах (лаб.)",
                "205-2*/С", "Бакусов П.А., Москаленко Л.П."));
        put(3, new Lesson("3 пара 12:30–14:00",
                "Техническая механика (пр.)", "313/С",
                "Ануфриев К.А."));
        put(3, new Lesson("4 пара 15:00–16:30",
                "Вычислительная математика и программирование в математических пакетах (л.)",
                "512/С", "Бакусов П.А.", Week.DENOMINATOR));
        put(3, new Lesson("5 пара 16:45–18:15",
                "Дискретная математика: математическая логика и теория графов (л.)",
                "701/С", "Полякова О.Р.", Week.DENOMINATOR));

        put(4, new Lesson("2 пара 10:45–12:15",
                "Архитектура ЭВМ и язык Ассемблера (л.)",
                "520/Г", "Москаленко Л.П.", Week.NUMERATOR));
        put(4, new Lesson("2 пара 10:45–12:15",
                "Экология (л.)", "220/Г",
                "Макарова С.В.", Week.DENOMINATOR));
        put(4, new Lesson("3 пара 12:30–14:00",
                "Математический анализ (л.)", "505/А",
                "Васильчук В.Ю."));
        put(4, new Lesson("4 пара 15:00–16:30",
                "Математический анализ (пр.)", "412/С",
                "Васильчук В.Ю.", Week.NUMERATOR));
        put(4, new Lesson("5 пара 16:45–18:15",
                "Дискретная математика: математическая логика и теория графов (пр.)",
                "326/С", "Полякова О.Р.", Week.NUMERATOR));

        put(5, new Lesson("1 пара 09:00–10:30",
                "Дифференциальные уравнения (пр.)", "406/С",
                "Караказьян С.А.", Week.DENOMINATOR));
        put(5, new Lesson("2 пара 10:45–12:15",
                "Объектно-ориентированное программирование (пр.)",
                "228*/Г", "Букунов С.В.", Week.DENOMINATOR));
        put(5, new Lesson("3 пара 12:30–14:00",
                "Математический анализ (пр.)", "502/С",
                "Васильчук В.Ю.", Week.DENOMINATOR));
    }
}

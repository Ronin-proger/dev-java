package com.example.schedule.model;

public class Lesson {

//    public enum Week {
//        BOTH,
//        NUMERATOR,
//        DENOMINATOR
//    }

    private final String time;
    private final String subject;
    private final String room;
    private final String teacher;
    private final Week week;

    public Lesson(String time, String subject, String room, String teacher) {
        this(time, subject, room, teacher, Week.BOTH);
    }

    public Lesson(String time, String subject, String room, String teacher,
            Week week) {
        this.time = time;
        this.subject = subject;
        this.room = room;
        this.teacher = teacher;
        this.week = week;
    }

    public String getTime() {
        return time;
    }

    public String getSubject() {
        return subject;
    }

    public String getRoom() {
        return room;
    }

    public String getTeacher() {
        return teacher;
    }

//    public boolean matchesWeek(boolean numerator) {
//        if (week == Week.NUMERATOR) {
//            return numerator;
//        }
//        if (week == Week.DENOMINATOR) {
//            return !numerator;
//        }
//        return true;
//    }

    public boolean matchesWeek(Week currentWeek) {
        if (week == Week.BOTH) {
            return true;
        }
        return week == currentWeek;
    }
}

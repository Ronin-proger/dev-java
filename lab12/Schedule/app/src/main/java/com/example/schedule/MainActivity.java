package com.example.schedule;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.example.schedule.model.Lesson;
import com.example.schedule.model.Timetable;
import com.example.schedule.model.Week;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_DAY = "day";
    private static final String KEY_NUMERATOR = "numerator";

    private ToggleButton tgWeekType;
    private LinearLayout daysRow;
    private LinearLayout lessonsContainer;
    private TextView tvDayTitle;
    private TextView tvEmptyDay;

    private Timetable timetable;
    private String[] dayNames;
    private Button[] dayButtons;
    private LayoutInflater inflater;

    private int selectedDay;
    private Week currentWeek;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), true);
        setContentView(R.layout.activity_main);

        tgWeekType = findViewById(R.id.tgWeekType);
        daysRow = findViewById(R.id.daysRow);
        lessonsContainer = findViewById(R.id.lessonsContainer);
        tvDayTitle = findViewById(R.id.tvDayTitle);
        tvEmptyDay = findViewById(R.id.tvEmptyDay);
        inflater = LayoutInflater.from(this);

        timetable = new Timetable();
        dayNames = getResources().getStringArray(R.array.weekdays);
        selectedDay = 0;
        currentWeek = Week.NUMERATOR;

        if (savedInstanceState != null) {
            selectedDay = savedInstanceState.getInt(KEY_DAY, 0);
            boolean numerator = savedInstanceState.getBoolean(KEY_NUMERATOR, true);
            currentWeek = numerator ? Week.NUMERATOR : Week.DENOMINATOR;
            tgWeekType.setChecked(numerator);
        }

        buildDayButtons();

        tgWeekType.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton buttonView,
                            boolean isChecked) {
                        currentWeek = isChecked ? Week.NUMERATOR : Week.DENOMINATOR;
                        showLessons();
                    }
                });

        showLessons();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_DAY, selectedDay);
        outState.putBoolean(KEY_NUMERATOR, currentWeek == Week.NUMERATOR);
    }

    private void buildDayButtons() {
        dayButtons = new Button[dayNames.length];

        for (int i = 0; i < dayNames.length; i++) {
            final int dayIndex = i;
            Button button = (Button) inflater.inflate(R.layout.item_day, daysRow, false);
            button.setText(dayNames[i]);
            button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    selectedDay = dayIndex;
                    updateDayButtons();
                    showLessons();
                }
            });
            daysRow.addView(button);
            dayButtons[i] = button;
        }
        updateDayButtons();
    }

    private void updateDayButtons() {
        for (int i = 0; i < dayButtons.length; i++) {
            int color = i == selectedDay
                    ? getColor(R.color.day_selected)
                    : getColor(R.color.day_normal);
            dayButtons[i].setBackgroundTintList(ColorStateList.valueOf(color));
            dayButtons[i].setTextColor(getColor(R.color.white));
        }
    }

    private void showLessons() {
        lessonsContainer.removeAllViews();

        List<Lesson> lessons = timetable.getLessons(selectedDay, currentWeek);
        tvDayTitle.setText(getString(R.string.day_title, dayNames[selectedDay]));

        if (lessons.isEmpty()) {
            tvEmptyDay.setVisibility(View.VISIBLE);
            return;
        }

        tvEmptyDay.setVisibility(View.GONE);
        for (int i = 0; i < lessons.size(); i++) {
            lessonsContainer.addView(createLessonView(lessons.get(i)));
        }
    }

//    private View createLessonView(Lesson lesson) {
//        LinearLayout block = new LinearLayout(this);
//        block.setOrientation(LinearLayout.VERTICAL);
//        int pad = (int) getResources().getDimension(R.dimen.lesson_pad);
//        block.setPadding(pad, pad, pad, pad);
//        block.setBackgroundResource(R.drawable.bg_lesson);
//        TextView tvTime = new TextView(this);
//        tvTime.setText(lesson.getTime());
//        TextView tvBody = new TextView(this);
//        tvBody.setText(getString(
//                R.string.lesson_format,
//                lesson.getSubject(),
//                lesson.getRoom(),
//                lesson.getTeacher()));
//        block.addView(tvTime);
//        block.addView(tvBody);
//        return block;
//    }

    private View createLessonView(Lesson lesson) {
        View block = inflater.inflate(R.layout.item_lesson, lessonsContainer, false);
        TextView tvTime = block.findViewById(R.id.tvLessonTime);
        TextView tvBody = block.findViewById(R.id.tvLessonBody);
        tvTime.setText(lesson.getTime());
        tvBody.setText(getString(
                R.string.lesson_format,
                lesson.getSubject(),
                lesson.getRoom(),
                lesson.getTeacher()));
        return block;
    }
}

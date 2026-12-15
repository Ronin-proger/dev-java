package com.example.schedule;

import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_DAY = "day";
    private static final String KEY_NUMERATOR = "numerator";

    private ToggleButton tgWeekType;
    private LinearLayout daysRow;
    private LinearLayout lessonsContainer;
    private TextView tvDayTitle;

    private Timetable timetable;
    private String[] dayNames;
    private Button[] dayButtons;

    private int selectedDay;
    private boolean numerator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), true);
        setContentView(R.layout.activity_main);

        tgWeekType = findViewById(R.id.tgWeekType);
        daysRow = findViewById(R.id.daysRow);
        lessonsContainer = findViewById(R.id.lessonsContainer);
        tvDayTitle = findViewById(R.id.tvDayTitle);

        timetable = new Timetable();
        dayNames = getResources().getStringArray(R.array.weekdays);
        selectedDay = 0;
        numerator = true;

        if (savedInstanceState != null) {
            selectedDay = savedInstanceState.getInt(KEY_DAY, 0);
            numerator = savedInstanceState.getBoolean(KEY_NUMERATOR, true);
            tgWeekType.setChecked(numerator);
        }

        buildDayButtons();

        tgWeekType.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton buttonView,
                            boolean isChecked) {
                        numerator = isChecked;
                        showLessons();
                    }
                });

        showLessons();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_DAY, selectedDay);
        outState.putBoolean(KEY_NUMERATOR, numerator);
    }

    private void buildDayButtons() {
        dayButtons = new Button[dayNames.length];
        int margin = dp(4);
        int width = (int) getResources().getDimension(R.dimen.day_btn_w);

        for (int i = 0; i < dayNames.length; i++) {
            final int dayIndex = i;
            Button button = new Button(this);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    width, ViewGroup.LayoutParams.WRAP_CONTENT);
            params.setMargins(margin, 0, margin, 0);
            button.setLayoutParams(params);
            button.setText(dayNames[i]);
            button.setAllCaps(false);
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

        List<Lesson> lessons = timetable.getLessons(selectedDay, numerator);
        tvDayTitle.setText(getString(R.string.day_title, dayNames[selectedDay]));

        if (lessons.isEmpty()) {
            TextView empty = new TextView(this);
            empty.setText(R.string.empty_day);
            empty.setTextColor(getColor(R.color.muted_color));
            empty.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
            empty.setGravity(Gravity.CENTER);
            empty.setPadding(0, dp(24), 0, 0);
            lessonsContainer.addView(empty);
            return;
        }

        for (int i = 0; i < lessons.size(); i++) {
            lessonsContainer.addView(createLessonView(lessons.get(i)));
        }
    }

    private View createLessonView(Lesson lesson) {
        LinearLayout block = new LinearLayout(this);
        block.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        int gap = (int) getResources().getDimension(R.dimen.lesson_gap);
        params.setMargins(0, 0, 0, gap);
        block.setLayoutParams(params);

        int pad = (int) getResources().getDimension(R.dimen.lesson_pad);
        block.setPadding(pad, pad, pad, pad);
        block.setBackgroundResource(R.drawable.bg_lesson);

        TextView tvTime = new TextView(this);
        tvTime.setText(lesson.getTime());
        tvTime.setTypeface(Typeface.DEFAULT_BOLD);
        tvTime.setTextColor(getColor(R.color.time_color));
        tvTime.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);

        TextView tvBody = new TextView(this);
        tvBody.setText(getString(
                R.string.lesson_format,
                lesson.getSubject(),
                lesson.getRoom(),
                lesson.getTeacher()));
        tvBody.setTextColor(getColor(R.color.body_color));
        tvBody.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);
        tvBody.setPadding(0, dp(4), 0, 0);

        block.addView(tvTime);
        block.addView(tvBody);
        return block;
    }

    private int dp(int value) {
        float density = getResources().getDisplayMetrics().density;
        return Math.round(value * density);
    }
}

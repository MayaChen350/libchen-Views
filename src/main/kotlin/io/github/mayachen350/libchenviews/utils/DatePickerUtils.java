package io.github.mayachen350.libchenviews.utils;

import android.widget.DatePicker;

import org.apache.commons.lang3.time.DateUtils;
import org.jetbrains.annotations.NotNull;

import java.util.Date;

class DatePickerUtils {

    private static DatePickerUtils instance;

    public DatePickerUtils getInstance() {
        return instance;
    }

    /** Get the date in {@link java.util.Date} format from a DatePicker android view widget.
     * <p>
     * It was made to be working on SDK 24+**/
    @NotNull
    public static Date exportDate(DatePicker datePicker) {
        return DateUtils.setYears(
                DateUtils.setMonths(
                        DateUtils.setDays(
                                new Date(0), datePicker.getDayOfMonth()
                        ), datePicker.getMonth()
                ), datePicker.getYear()
        );
    }

    @NotNull
    public static Long exportTimestamp(DatePicker datePicker) {
        return exportDate(datePicker).getTime();
    }
}

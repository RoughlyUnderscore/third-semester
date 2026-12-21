package com.runderscore.tasks.sixth.locale;

import com.runderscore.tasks.sixth.enums.Language;

import java.util.Map;

public class Messages {
  private final static Map<String, String> RUSSIAN = Map.ofEntries(
    Map.entry("header", "Выберите опцию:\n1. Расчёт расстояния между точками\n2. Расчёт площади треугольника по сторонам"),
    Map.entry("input.request", "(1/2) > "),
    Map.entry("input.invalid", "Неверная опция. Выберите: 1, 2."),
    Map.entry("response", "Ответ: %.3f"),
    Map.entry("response.error", "Не удалось вывести отформатированный ответ. Raw-формат: %s"),
    Map.entry("triangle.side1", "Введите 1 сторону | "),
    Map.entry("triangle.side2", "Введите 2 сторону | "),
    Map.entry("triangle.side3", "Введите 3 сторону | "),
    Map.entry("input.non-rational-number", "Введите действительное число. Процесс будет запущен заново."),
    Map.entry("distance.coordinate.x1", "Введите координату x1 | "),
    Map.entry("distance.coordinate.y1", "Введите координату y1 | "),
    Map.entry("distance.coordinate.x2", "Введите координату x2 | "),
    Map.entry("distance.coordinate.y2", "Введите координату y2 | ")
  );

  private final static Map<String, String> ENGLISH = Map.ofEntries(
    Map.entry("header", "Select option:\n1. Calculate distance between points\n2. Calculate triangle's area using its side lengths"),
    Map.entry("input.request", "(1/2) > "),
    Map.entry("input.invalid", "Invalid option. Select: 1, 2."),
    Map.entry("response", "Result: %.3f"),
    Map.entry("response.error", "Could not format the answer. Raw value: %s"),
    Map.entry("triangle.side1", "Input side 1 | "),
    Map.entry("triangle.side2", "Input side 2 | "),
    Map.entry("triangle.side3", "Input side 3 | "),
    Map.entry("input.non-rational-number", "Input a rational number. The process will now restart."),
    Map.entry("distance.coordinate.x1", "Input x1 | "),
    Map.entry("distance.coordinate.y1", "Input y1 | "),
    Map.entry("distance.coordinate.x2", "Input x2 | "),
    Map.entry("distance.coordinate.y2", "Input y2 | ")
  );

  private final Map<String, String> selected;

  public Messages(final Map<String, String> selected) {
    this.selected = selected;
  }

  public Messages(final Language language) {
    this(switch(language) {
      case ENGLISH -> ENGLISH;
      case RUSSIAN -> RUSSIAN;
      default -> throw new IllegalArgumentException("Could not find mappings for an unknown language.");
    });
  }

  public String get(final String key) {
    return this.selected.get(key);
  }

  public String get(final String key, final Object... args) {
    final String raw = this.selected.get(key);
    if (raw == null) {
      return raw;
    }

    return raw.formatted(args);
  }
}

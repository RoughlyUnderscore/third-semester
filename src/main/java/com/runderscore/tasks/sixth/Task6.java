package com.runderscore.tasks.sixth;

import com.runderscore.tasks.sixth.config.AppConfig;
import com.runderscore.tasks.sixth.enums.Command;
import com.runderscore.tasks.sixth.enums.Language;
import com.runderscore.tasks.sixth.exceptions.InvalidCommandException;
import com.runderscore.tasks.sixth.locale.Messages;

import java.util.Locale;
import java.util.Scanner;

public class Task6 {
  public void task() {
    final Scanner sc = new Scanner(System.in);

    final Language language = Language.getLanguage(Locale.getDefault(Locale.Category.DISPLAY).getLanguage());
    final AppConfig appConfig = new AppConfig(language);
    final Messages messages = appConfig.getMessages();

    IO.println(messages.get("header"));

    Calculator<? extends Input, ? extends Number> calculator;

    while (true) {
      IO.print(messages.get("input.request"));
      try {
        calculator = switch (Command.fromValue(sc.nextLine())) {
          case DISTANCE_BETWEEN_POINTS -> new DistanceCalculator(appConfig);
          case TRIANGLE_AREA_HERON -> new TriangleAreaCalculator(appConfig);
        };
        break;
      } catch (final InvalidCommandException ex) {
        IO.println(messages.get("input.invalid"));
      }
    }

    final String result = calculator.getAndCalculate(sc).toString();

    try {
      IO.println(messages.get("response", Double.valueOf(result)));
    } catch (final NumberFormatException ex) {
      System.err.printf(messages.get("response.error", result));
    }
  }
}

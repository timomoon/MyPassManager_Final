
package ru.vsu.cs.oop.nuriev_t_m.my_pass_manager;

import java.util.Scanner;

public class ConsoleApp {
    public static void main(String[] args) {
        PasswordManager manager = new PasswordManager();
        FileManager fileManager = new FileManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nМенеджер паролей");
            System.out.println("1. Показать все записи");
            System.out.println("2. Добавить запись");
            System.out.println("3. Изменить пароль");
            System.out.println("4. Удалить запись");
            System.out.println("5. Сохранить данные");
            System.out.println("6. Загрузить данные");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");
            int choice = Integer.parseInt(scanner.nextLine());
            if (choice == 0) {
                break;
            }

            switch (choice) {
                case 1:
                    for (PasswordEntry entry : manager) {
                        System.out.println("ID: " + entry.getId());
                        System.out.println("Сервис: " + entry.getServiceName());
                        System.out.println("Логин: " + entry.getUsername());
                        System.out.println("Пароль: " + entry.getPassword());
                        System.out.println();
                    }
                    break;

                case 2:
                    System.out.print("Сервис: ");
                    String service = scanner.nextLine();

                    System.out.print("Логин: ");
                    String username = scanner.nextLine();

                    System.out.print("Пароль: ");
                    String password = scanner.nextLine();

                    manager.addEntry(new PasswordEntry(service, username, password));
                    System.out.println("Запись добавлена");
                    break;

                case 3:
                    System.out.print("Введите ID записи: ");
                    String editId = scanner.nextLine();

                    PasswordEntry editEntry = manager.findById(editId);

                    if (editEntry != null) {
                        System.out.print("Новый пароль: ");
                        editEntry.setPassword(scanner.nextLine());
                        System.out.println("Пароль изменён");
                    } else {
                        System.out.println("Запись не найдена");
                    }
                    break;

                case 4:
                    System.out.print("Введите Id записи: ");
                    String deleteId = scanner.nextLine();

                    PasswordEntry deleteEntry = manager.findById(deleteId);

                    if (deleteEntry != null) {
                        manager.removeEntry(deleteEntry);
                        System.out.println("Запись удалена.");
                    } else {
                        System.out.println("Запись не найдена");
                    }
                    break;

                case 5:
                    System.out.print("Напишите имя файла: ");
                    String saveFile = scanner.nextLine();

                    try {
                        fileManager.save(manager, saveFile);
                        System.out.println("Данные сохранены");
                    } catch (Exception e) {
                        System.out.println("Ошибка сохранения: " + e.getMessage());
                    }
                    break;

                case 6:
                    System.out.print("Напишите имя файла: ");
                    String loadFile = scanner.nextLine();

                    try {
                        manager = fileManager.load(loadFile);
                        System.out.println("Данные загрузились");
                    } catch (Exception e) {
                        System.out.println("Загрузка не удалась: " + e.getMessage());
                    }
                    break;

                default:
                    System.out.println("Такой команды нет");
            }
        }

        scanner.close();
        System.out.println("программа работает успешно");
    }
}

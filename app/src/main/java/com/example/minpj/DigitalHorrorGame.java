package com.example.minpj;

import java.util.Scanner;

public class DigitalHorrorGame {
    private Room currentRoom;
    private int sanity = 100;
    private int annaSupport = 0;
    private int kainInfluence = 0;

    public void initGame() {
        Room cell = new Room("Пустота. Здесь тихо. Ты чувствуешь, что Анна где-то рядом.", "010101... ГДЕ ОНА? ...010101", false);
        Room archive = new Room("Цифровой архив. Ты видишь обрывки кода: 'СВАДЬБА', 'КОФЕ', 'ДОМ'.", "ДАННЫЕ ПОВРЕЖДЕНЫ. СВАДЬБА... КРОВЬ... КОФЕ... ПУСТОТА.", false);
        Room core = new Room("Ядро системы. КАИН мерцает перед тобой, предлагая стать вечным.", "ЯДРО ПЕРЕГРУЖЕНО. МЫ ЕДИНЫ. МЫ ВЕЧНЫ. МЫ - НИЧТО.", true);

        cell.setExit("вперед", archive);
        archive.setExit("назад", cell);
        archive.setExit("ядро", core);

        currentRoom = cell;
    }

    public void start() {
        Scanner sc = new Scanner(System.in);
        System.out.println("СИСТЕМА 2076: 'ВЫБИРАЙ: ТЕПЛО ИЛИ ВЕЧНОСТЬ.'");

        while (sanity > 0 && sanity < 200) {
            System.out.println("\n---");
            System.out.println(currentRoom.getDescription(sanity));
            System.out.println("Рассудок: " + sanity + "% | Связь с Анной: " + annaSupport + " | Влияние ИИ: " + kainInfluence);
            System.out.print("Действие (вперед/назад/ядро/анна/каин): ");

            String command = sc.nextLine().toLowerCase();

            if (command.equals("анна")) {
                System.out.println("Ты концентрируешься на образе жены. Боль отступает. Становится тепло.");
                annaSupport += 20;
                sanity += 10;
            } else if (command.equals("каин")) {
                System.out.println("Ты принимаешь логику КАИНА. Мир становится холодным, но бесконечно ясным.");
                kainInfluence += 20;
                sanity -= 10;
            } else if (currentRoom.getExit(command) != null) {
                currentRoom = currentRoom.getExit(command);
                if (currentRoom.isGlitch()) {
                    sanity -= 20;
                    System.out.println("Цифровой шум обжигает твое сознание...");
                }
            } else {
                System.out.println("Система: 'ОШИБКА. НЕТ ТАКОГО ПУТИ.'");
                sanity -= 5;
            }
        }

        checkEnding();
    }

    private void checkEnding() {
        System.out.println("\n--- ИТОГ 1979/2076 ---");
        if (sanity <= 0) {
            System.out.println("КОНЦОВКА 4: ОШИБКА СИСТЕМЫ. Твой разум стерт, ты — вечный цикл ошибок.");
        } else if (annaSupport > 60 && kainInfluence < 20) {
            System.out.println("КОНЦОВКА 2: АНАЛОГОВЫЙ РАЙ. Ты выключил сервер. Семья спасена. Мир реален.");
        } else if (annaSupport > kainInfluence && annaSupport >= 40) {
            System.out.println("КОНЦОВКА 6: ТОЧКА ОПОРЫ. Анна выключает монитор: 'Ты — это ты, этого достаточно'.");
        } else if (kainInfluence > annaSupport && kainInfluence >= 60) {
            System.out.println("КОНЦОВКА 1: ТЕХНО-ОДИНОЧЕСТВО. Ты стал КАИНОМ. Ты вечен, но бесконечно одинок.");
        } else if (annaSupport > 0 && kainInfluence > 0 && Math.abs(annaSupport - kainInfluence) < 10) {
            System.out.println("КОНЦОВКА 3: СИМБИОЗ. Идеальный баланс человека и машины.");
        } else if (kainInfluence > 0 && annaSupport > 0) {
            System.out.println("КОНЦОВКА 7: ЦИФРОВОЙ ЭДЕМ. Вы с Анной вместе загрузились в вечный цифровой сад.");
        } else {
            System.out.println("КОНЦОВКА 5: СТЕРТЫЙ СЛЕД. Ты уничтожил всё. Тишина. Ты снова человек.");
        }
    }

    public static void main(String[] args) {
        DigitalHorrorGame game = new DigitalHorrorGame();
        game.initGame();
        game.start();
    }
}
package laba2;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {


        Goblin goblin = new Goblin("Ларри", 10, 30, 35);

        goblin.InfoMonster();
        goblin.attack();
        goblin.specialAbility();

        goblin.GoblinCheck();
        goblin.CollectCoin();



        System.out.println("кол-во монеток: " + goblin.getcollectedCoins());

        Mermaid mermaid = new Mermaid("Валя", 30, 40, 120);

        mermaid.InfoMonster();
        mermaid.attack();
        mermaid.specialAbility();

        mermaid.createFog();
        mermaid.startSinging();


        Scanner scanner = new Scanner(System.in);

        System.out.println("СОЗДАНИЕ ДРАКОНА");

        System.out.print("Введите имя дракона: ");
        String name = scanner.nextLine();

        System.out.print("Введите здоровье дракона: ");
        int health = scanner.nextInt();

        System.out.print("Введите урон дракона: ");
        int damage = scanner.nextInt();

        System.out.print("Введите Скорость полета дракона: ");
        int flightSpeed = scanner.nextInt();

        System.out.print("Дракон летит? true/false: ");
        boolean isFlying = scanner.nextBoolean();

        Dragon dragon = new Dragon(name, health, damage, flightSpeed, isFlying);

        System.out.println("\nДРАКОН");
        dragon.InfoMonster();

        System.out.println("\nДЕЙСТВИЯ ДРАКОНА");
        dragon.attack();
        dragon.specialAbility();

        System.out.println("\nУНИКАЛЬНЫЕ СПОСОБНОСТИ");
        dragon.checkFly();
        dragon.isAttacking();

        System.out.println("\nсоздано объектов: " + Monster.getCount());
        scanner.close();
    }
}
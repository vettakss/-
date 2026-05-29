package laba2;


abstract class Monster {
    private String name;
    private int health;
    private int damage;
    private static int count = 0;

    public Monster() {
        this("Неизвестный монстр", 0, 0);
    }

    public Monster(String name, int health, int damage) {
        this.name = name;
        this.health = health;
        this.damage = damage;
        count++;
    }



    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int getHealth() {
        return health;
    }
    public void setHealth(int health) {
        this.health = health;
    }

    public int getDamage() {
        return damage;
    }
    public void setDamage(int damage) {
        this.damage = damage;
    }



    public abstract void attack();
    public abstract void specialAbility();


    public static int getCount() {
        return count;
    }

    public void InfoMonster() {
        System.out.println("Имя: " + name + ", Здоровье: " + health + ", Урон: " + damage);
    }
}


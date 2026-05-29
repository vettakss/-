package laba2;

class Goblin extends Monster{
    private int stealth;
    private int collectedCoins;

    public Goblin(String name, int health, int damage, int stealth){
        super(name, health, damage);
        this.stealth = stealth;
        this.collectedCoins = 0;
    }


    @Override
    public void attack(){
        System.out.println(getName() + " атакует копьем!");
    }

    @Override
    public void specialAbility(){
        System.out.println(getName() + " тихо пробирается со скрытностью " + stealth);
    }


    public void GoblinCheck(){
        if (stealth < 30){
            System.out.println("вы заметили гоблина!");
        } else {
            System.out.println("вы не заметили гоблина! Он украл у вас золото!");
        }
    }


    public void CollectCoin(){
        collectedCoins++;
        System.out.println(getName() + " нашел 1 монетку! Баланс: " + collectedCoins);
    }



    public int getStealth(){
        return stealth;
    }
    public void setStealth(int stealth){
        this.stealth = stealth;
    }
    public int getcollectedCoins(){
        return collectedCoins;
    }
}

package laba2;
class Mermaid extends Monster {
    private int charm;
    public Mermaid(String name, int health, int damage, int charm) {
        super(name, health, damage);
        this.charm = charm;
    }


    @Override
    public void attack(){
        System.out.println(getName() + " атакует острыми зубами!");
    }


    @Override
    public void specialAbility(){
        System.out.println(getName() + " очаровывает силой: " + charm);
    }


    public void startSinging(){
        System.out.println(getName() + " начинает петь свою песню. Будьте осторожнее!");
    }


    public void createFog(){
        setDamage(getDamage() + 5);
        System.out.println(getName() + " создает туман! Урон русалки становится: " + getDamage());
    }


    public int getCharm(){
        return charm;
    }
    public void setCharm(int charm){
        this.charm = charm;
    }

}
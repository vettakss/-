package laba2;

class Dragon extends Monster {
    private int flightSpeed;
    private boolean isFlying;

    public Dragon(String name, int health, int damage, int flightSpeed, boolean isFlying){
        super(name, health, damage);
        this.flightSpeed = flightSpeed;
        this.isFlying = isFlying;

    }


    @Override
    public void attack() {
        System.out.println(getName() + " атакует огненными шарами!");
    }

    @Override
    public void specialAbility() {
        System.out.println(getName() + " летит со скоростью " + flightSpeed);
    }


    public void checkFly(){
        if (isFlying) {
            System.out.println("Дракон в небе!");
        } else {
            System.out.println("Дракон на земле!");
        }
    }

    public void isAttacking(){
        if (flightSpeed > 30) {
            System.out.println("Дракон очень быстрый");
        } else {
            System.out.println("Дракон медленный");
        }
    }


    public int getflightSpeed(){
        return flightSpeed;
    }
    public void setflightSpeed(int flightSpeed){
        this.flightSpeed = flightSpeed;
    }
    public boolean isFlying(){
        return isFlying;
    }
}
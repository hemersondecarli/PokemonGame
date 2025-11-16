public class Stats {

    public String name;
    public int hp;
    public int attack;
    public int defense;
    public int level;
    public double exp;

    public Stats(String name, int hp, int attack, int defense, int level, double exp){
        this.name=name;
        this.hp=hp;
        this.attack=attack;
        this.defense=defense;
        this.level=level;
        this.exp=exp;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public int getDefense() {
        return defense;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }


}

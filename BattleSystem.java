class Character {
    String name;

    public Character(String name) {
        this.name = name;
    }

    
    public void attack() {
        System.out.println(name + " attacks in a basic way!");
    }
}


class Warrior extends Character {
    public Warrior(String name) {
        super(name);
    }

    @Override
    public void attack() {
        System.out.println(name + " swings a mighty sword with high defense!");
    }
}


class Mage extends Character {
    public Mage(String name) {
        super(name);
    }

    @Override
    public void attack() {
        System.out.println(name + " casts a powerful fireball using mana!");
    }
}


class Archer extends Character {
    public Archer(String name) {
        super(name);
    }

    @Override
    public void attack() {
        System.out.println(name + " shoots a deadly arrow from long range!");
    }
}


public class BattleSystem {
    public static void main(String[] args) {
        
        Character[] army = {
            new Warrior("Thor"),
            new Mage("Merlin"),
            new Archer("Robin")
        };

        
        for (Character c : army) {
            c.attack();   
        }
    }
}


public class VirtualPet {
    private int happiness, hunger;
    private String name;

    public VirtualPet(String n) {
        name = n;
        happiness = 5;
        hunger = 5;
    }

    public VirtualPet(String n, int hap, int hung) {
        name = n;
        happiness = hap;
        hunger = hung;
    }

    public String getName() {
        return name;
    }
    public int getHunger() {
        return hunger;
    }
    public int getHappiness() {
        return happiness;
    }

    public void feed() {
        if (hunger - 3 < 0) {
            hunger = 0;
        } else {
            hunger = hunger - 3;
        }
    }

    public void play() {
        if (hunger + 1 > 10) {
            hunger = 10;
        } else {
            hunger = hunger + 1;
        }
        if (happiness + 2 > 10) {
            happiness = 10;
        } else {
            happiness = happiness + 2;
        }
    }
    
    public boolean isHappy(){
    if (happiness >=7 && hunger<5){
    return true;
    }else{return false;}
    }
    
    public String toString(){
    return ""+name+"(hunger "+hunger+", happiness "+happiness+" )";
    
    }
}

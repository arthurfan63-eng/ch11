public class Hero {
    private int maxHp, power,Hp;
    private String name;
    private static int heroCount;

    public Hero(String n, int MaxHp, int Power) {
		heroCount++;
		maxHp = MaxHp;
		Hp = MaxHp;
		power = Power;
		name = n;
    }
    


    public String getName() {
        return name;
    }
    public int getHp() {
        return Hp;
    }
    public int getPower() {
        return power;
    }
    
    
    public static int getHeroCount(){
	return heroCount;
    }


    
    
    public boolean isDefeated(){
	if(Hp >0){
		return false;
	}
	return true;
    }
    
    public boolean attack(Hero target){
		
		
	if(target.isDefeated() || Hp <=0 || target == this){
		
	return false;
	}
	target.takeDamage(power);
	
	return true;
    }
    
    public void takeDamage(int amount){
	Hp = Hp- amount;
	if(Hp<=0){
		Hp = 0;
	}
    }
        public void heal(int amount){
	if (Hp <0){
	Hp = Hp + amount;
	if(Hp>=maxHp){
		Hp = maxHp;
	}
    }
}
    

    
public String toString() {
	if (Hp >0){
    return ""+name+" [HP "+Hp+"/"+maxHp+"]";
}
    return ""+name+" [Defeated]";
}

}

}

public class Wordle {
    private int guessL;
    private String name, map;
    private boolean solved;
    private static int heroCount;

    public WordleGame(String secret) {
		name = secret;
		guessL = 6;
		solved =false;
		map = "-----";
    }
    


    public int getGuessesLeft() {
        return guessL;
    }
    public boolean isSolved() {
        return solved;
    }
    public boolean isOver() {
        if(solved == true || guessL == 0){ return true;
        }
        return false;
    }
    



    
    
    public String guess(String word){
	for(int i =0;i<5;i++){
	String temp = word.substring(i,i);
	if (name.substring(i,i).contains(temp){
	map.substring(i,i) = "Y"
	}
	if (temp.equals(name.substring(i,i))){
	map.substring(i,i) = "G"
	}
	System.out.println(map);
	map = "-----"
	}
    }
    

public String toString() {
	if (Hp >0){
    return ""+name+" [HP "+Hp+"/"+maxHp+"]";
}
    return ""+name+" [Defeated]";
}

}

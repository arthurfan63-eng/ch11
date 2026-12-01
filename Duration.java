public class Duration {
    private int hour,min,sec,total;
    private String name;

    public Duration(int hou, int m, int s) {
		hou = hou*3600;
		m = m*60;
		s = m + hou + s;
        hour = s/3600;
        min = s%3600/60;
        sec = s%60;
    }
    
    
    public Duration(int s) {
        hour = s/3600;
        min = s%3600/60;
        sec = s%60;
    }

    public int getHours() {
        return hour;
    }
    public int getMinutes() {
        return min;
    }
    public int getSeconds() {
        return sec;
    }
    
    
    public int getTotalSeconds(){
	total = sec;
	total = total + (hour*3600) + (min * 60);
	return total;
    }

    public Duration add(Duration other){
	int sec1 = other.getTotalSeconds();
	int sec2 = hour*3600+sec + min*60;
	
	Duration newD = new Duration(sec1 + sec2);
	return newD;
    }
    
    
    public boolean equals(Duration other){
	int osec = other.getSeconds();
	int omin = other.getMinutes();
	int ohour = other.getHours();
	
	if(osec == sec && omin == min && ohour == hour){
		return true;
	}
	return false;
    }
    
    public void increment(int secs){
		int s = hour*3600+sec + min*60 + secs;
    
        hour = s/3600;
        min = s%3600/60;
        sec = s%60;
    
    }
    

    
public String toString() {
    return String.format("%d:%02d:%02d", hour, min, sec);
}

}

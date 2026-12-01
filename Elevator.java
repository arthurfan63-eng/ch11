public class Elevator {
    private int Top,current,travelled;
    private String name;

    public Elevator(int top) {
        Top = top;
        current = 1;
        travelled = 0;
    }

    public int getCurrentFloor() {
        return current;
    }
    public int getFloorsTravelled() {
        return travelled;
    }
    
    public boolean goTo(int floor){
    if (floor >=1 && floor<= Top && floor!=current ){
    if (floor< current){

    travelled = travelled+ current-floor;
    current = floor;
    return true;
    }else{
    travelled = travelled- current+ floor;
    current = floor;
    return true;
    }
    }else{
    return false;
    }
    }

    
    public String toString(){
    return "Floor "+current+" of "+Top;
    
    }
}

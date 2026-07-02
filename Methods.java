class time {
    private int play;
    private int work;
    
    public time(int play , int work){
        this.play = play;
        this.work = work;
    }
    
    public int getplay(){
        return play;
    }
    
    public int getwork(){
        return work;
    }
}

public class Methods{
    public static void main(String[] args){
        time obj = new time(1 ,6);
        
        System.out.println(obj.getplay());
        System.out.println(obj.getwork());
    }
}
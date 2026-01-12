package generic.demo04;

public class Math <T extends Number>{
    private T number;
    public Math(T number){
        this.number = number;
    }
    public T getNumber(){
        return number;
    }
}

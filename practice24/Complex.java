package practice24;

public class Complex {
    private int real;
    private int image;

    public Complex(){
        real=2;
        image=4;
    }

    public Complex(int real,int image){
        this.real=real;
        this.image=image;
    }

    @Override
    public String toString(){
        if(image<0){
            return real+""+image+"i";
        }
        return real+"+"+image+"i";
    }
}

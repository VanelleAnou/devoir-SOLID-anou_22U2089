package LSP.avant;

public class Rectangle {
    protected int width;
    protected int height;
    public void setWidth(int width){
        this.width=width;
    }
    public void setHeigth(int height){
        this.height=height;
    }
    public int getArea(){
        return width* height;
    }
}

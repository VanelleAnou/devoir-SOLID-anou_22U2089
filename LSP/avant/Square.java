package LSP.avant;

public class Square extends Rectangle {
    @Override
    public void setWidth(int width){
        super.setWidth(width);
        super.setHeigth(width);
    }

    @Override
    public void setHeigth(int height){
        super.setWidth(height);
        super.setHeigth(height);
    }
}

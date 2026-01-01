interface Resizable{
    void resizewidth(int width);
    void resizeheight(int height);
}
class Rectangle implements Resizable{
    private int width;
    private int height;
    @Override
    public void resizewidth(int width){
        this.width=width;
        System.out.println("Width resized to: "+width);
    }
    @Override
    public void resizeheight(int height){
        this.height=height;
        System.out.println("Height resized to: "+height);
    }

}
public class resize {
    public static void main(String[] args) {
        Rectangle rect=new Rectangle();
        rect.resizewidth(50);
        rect.resizeheight(100);
    }
}

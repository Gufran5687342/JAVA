interface resizeable {
    void rezizewidth(int width);
    void resizeheight(int height);
}
class Rectangle implements resizeable{
    private int height;
    private int width;
    public Rectangle(int width , int height){
        this.width = width;
        this.height = height;
    }
    public void resizeheight(int newheight){
        this.height =newheight;
    }
    public void resizewidth(int newwidth){
        this.width = newwidth;
    }
}
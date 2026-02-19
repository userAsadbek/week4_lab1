
public class Main{

  private  float width;
   private  float length;

 public  Main(){
     width=1;
     length=1;
  }
    public Main(float w, float l) {
        width = w;
        length = l;
    }
  public void setLength(float l){
    if(l>=0 && l<=20) {
    length=l;
 }
     else {
        System.out.println("Length must be bewtween 0.0 and 20.0");
     } }
  public void setWidth(float w){
    if(w>=0 && w<=20) {
        width=w;
    }
     else{   System.out.println("LENGHT BETWEEN 0.0 and 20.0 enter again");

    }
 }
  public float getWidth(){
     return width;
    }
  public  float getLength(){
     return length;
    }
   public void Area(){
        System.out.printf("AREA is %.2f\n",width*length);
    }

    public static void main(String []args){
      Main rect1=new Main();
      rect1.Area();
      Main rect=new Main(10,5);
      rect.Area();
      rect.setWidth(5);
      rect.Area();
    }
}

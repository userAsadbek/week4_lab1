public class Invoice {
    private String partNum;
    private String descrp;
    private int quantity;
    private double cost;
    public Invoice(){
       partNum="0000000";
       descrp="";
       quantity=0;
       cost=0.0;

    }
    public Invoice(String d, String num, int q, double c){
        descrp=d;
        partNum=num;
       setQuantity(q);
       setPrice(c);
    }
    public void setNumber(String p){
        this.partNum=p;
    }
    public void setDescrp(String d){
        this.descrp=d;
    }
    public void setQuantity(int n){
        if(n>0) {
        this.quantity=n; }
        else this.quantity=0;
    }
    public void setPrice(double cost) {
        if (cost >=0) {
            this.cost = cost;
        }
        else this.cost=0;
    }
    public String getNumber() {
      return this.partNum;
        }
     public String getDescrp(){
        return this.descrp;
     }
     public int getQuantity(){
        return this.quantity;
     }
     public double getCost(){
        return this.cost;
     }
     public double getInvoiceAmount(){
        return this.quantity*this.cost;
     }
     public  static void main(String[]agrs){
       Invoice c=new Invoice("SUPURGI777","078541",15,5.04);
         System.out.println("Part Number: " + c.getNumber());
         System.out.println("Description: " + c.getDescrp());
         System.out.println("Invoice Amount: " + c.getInvoiceAmount());
    }

}

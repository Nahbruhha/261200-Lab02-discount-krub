//680610795 Supawat Udomsaree
public class Book {
    String title;
    String author;
    double price;

    public Book() {
        this("unknown title" , "unknown auther" , 0.0);
    }

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
        if (price>0){
            this.price= price;
        }
    }

    public String getDetails(){
        return "Title: "+this.title+"\n"+
                "Auther: "+this.author+"\n"+
                "Price: "+this.price+"\n";
    }

    public void updatePrice(double newPrice) {
        this.price = newPrice;
    }

    public void applyDiscount(double discountPercent) {
        if (discountPercent <= 0.0 || discountPercent >= 100.0) {
            System.out.println("Invalid discount percentage.");
            return;
        }
        double discountPrice = this.price*(discountPercent/100.0);
        double newPrice = this.price - discountPrice ;
        this.price = newPrice;
        System.out.println("โชคดีเอ็งมีส่วนลด "+discountPercent+" % ว่ะ\n"+"ราคาเหลือแค่ "+newPrice+" บาทเองนะเว้ย");

    }
}
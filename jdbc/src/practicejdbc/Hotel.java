package practicejdbc;

public class Hotel {
    private String hotelName;
    private String hotelOwnerName;
    private int no_of_Emp;
    private String topProduct1;
    private String topProduct2;
    private int oneDayProfit;
    private int oneDayLoss;

    public Hotel(String hotelName, String hotelOwnerName, int no_of_Emp,
                 String topProduct1, String topProduct2, int oneDayProfit, int oneDayLoss) {
        this.hotelName = hotelName;
        this.hotelOwnerName = hotelOwnerName;
        this.no_of_Emp = no_of_Emp;
        this.topProduct1 = topProduct1;
        this.topProduct2 = topProduct2;
        this.oneDayProfit = oneDayProfit;
        this.oneDayLoss = oneDayLoss;
    }

    @Override
    public String toString() {
        return "Hotel Name       : " + hotelName + "\n" +
               "Owner Name       : " + hotelOwnerName + "\n" +
               "No. of Employees : " + no_of_Emp + "\n" +
               "Top Product 1    : " + topProduct1 + "\n" +
               "Top Product 2    : " + topProduct2 + "\n" +
               "One Day Profit   : ₹" + oneDayProfit + "\n" +
               "One Day Loss     : ₹" + oneDayLoss;
    }
}

public class Seat{
   String seatID;
   SeatType seatType;
   String row;
   boolean isAvailable;

   static int counter=1;

 public Seat(SeatType type, String row){
   seatID= "S" +counter++;
   this.seatType=type;
   this.row=row;
   isAvailable=true;


   //String seatTypes[]={"VIP","Premium","Luxury"};
}

public String getSeatID(){
     return seatID;
}

public SeatType getSeatType(){
     return seatType;
}

public String getRow(){
    return row;
}

public boolean isAvailable(){
    return isAvailable;
}

public String toString(){
    return String.format("%s %s %s %.2f %b",seatID,row,seatType,seatType.price,isAvailable);
   }
} 

    enum SeatType{
    VIP(20),
    Premium(15),
    Regular(10);

    double price;

    SeatType(double price){
    this.price=price;
  }
}

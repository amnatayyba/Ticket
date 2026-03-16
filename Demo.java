
public class Demo{

   public static void main (String[] args){


   Seat seat1=new Seat(SeatType.VIP,"A");
   System.out.println(seat1);

Movie movie1=new Movie("Avengers","Action",120,"7:00 PM");
Movie movie2=new Movie("Frozen","Animation",100,"5:00 PM");

CinemaScreen screen1 = new CinemaScreen("Screen1","IMAX",movie1);
CinemaScreen screen2 = new CinemaScreen("Screen2","3D",movie2);

CityCinema branch1=
          new CityCinema("Emporium Cinema","Lahore","Johar Town",2);

branch1.addScreen(0,screen1);
branch1.addScreen(1,screen2);
     
System.out.println(branch1);
   }
}
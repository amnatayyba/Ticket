public class CinemaScreen{
   String screenName;
   String screenType;
   Movie movie;
   Seat seats[][];

  public CinemaScreen(String name,String type,Movie movie){
      this.screenName=name;
      this.screenType=type;
      this.movie=movie;

      seats=new Seat[5][];
      seats[0]=new Seat[10];
      seats[1]=new Seat[11];
      seats[2]=new Seat[12];
      seats[3]=new Seat[13];
      seats[4]=new Seat[14];

   for(int i=0; i<seats.length;i++){
        for(int j=0; j<seats[i].length;j++){
          seats[i][j]=new Seat(SeatType.Premium,"Row"+i);
    } 
  }
}
   public void displaySeats(){

      for(int i=0; i<seats.length;i++){
       System.out.println();
        for(int j=0; j< seats[i].length;j++)
           System.out.print(seats[i][j]+ " ");
      }
   }

public String toString(){
   StringBuilder sb = new StringBuilder();

   sb.append("\nScreen: ").append(screenName);
   sb.append("  Type: ").append(screenType);
   sb.append("  Movie: ").append(movie);
   sb.append("\n");

    for(int i = 0; i < seats.length; i++){
        sb.append("Row ").append(i).append(" : ");

     for(int j = 0; j < seats[i].length; j++){
            sb.append(seats[i][j].getSeatID()).append(" ");
        }
  sb.append("\n");
    }
    return sb.toString();
  }
}
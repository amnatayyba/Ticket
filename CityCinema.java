public class CityCinema{
   String cinemaName;
    String city;
    String address;
   CinemaScreen  screens[];
  
   
  CityCinema(String cinemaName,  String city, String address,int screenCount){
   this.cinemaName=cinemaName;
   this.city=city;
   this.address=address;
   screens=new CinemaScreen[screenCount];
   for(int i=0; i<screens.length; i++)
      screens[i]=new CinemaScreen("Screen"+(i+1),"2D",null);
   
   }

public void addScreen(int index, CinemaScreen screen){
    screens[index] = screen;
}

   public String toString(){
      StringBuilder stringBuilder=new StringBuilder();
      for(int i=0; i<screens.length;i++)
              stringBuilder.append(screens[i].toString());
      return stringBuilder.toString();

  }
}
  
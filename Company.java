public class Company {

   String companyName;
   CityCinema branches[];

 public Company(String companyName, int branchCount){
      this.companyName = companyName;
      branches = new CityCinema[branchCount];
    }

    public void addBranch(int index, CityCinema branch){
        branches[index] = branch;
    }

    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Company: ").append(companyName).append("\n");

        for(int i = 0; i < branches.length; i++){
            if(branches[i] != null){
                sb.append(branches[i].toString()).append("\n");
            }
        }

        return sb.toString();
    }
}
 
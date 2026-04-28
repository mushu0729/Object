public class dept {
    int deptno;
    String dname;
    String location;
    public dept(int deptno, String dname, String location){
        this.deptno = deptno;
        this.dname = dname;
        this.location = location;
    }
    public void displaydept(){
        System.out.println("Dept No: "+deptno +"\n" +"Dept name: "+dname +"\n" +"location: "+location);
    }
}

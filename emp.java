public class emp {
    String ename;
    int age;
    long phno;
    dept d;
    public emp(String ename, int age, long phno, int deptno,String dname, String location){
        this.ename = ename;
        this.age = age;
        this.phno = phno;
        d = new dept(deptno, dname, location);
    }
    // public void createdept(){
        
    // }
    public void displayemp(){
        System.out.println("The Employee Details are:");
        System.out.println("Name: "+ename +"\n" +"Age: "+age +"\n" +"Phone: "+phno);
        d.displaydept();
    }

}

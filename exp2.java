class laptop{
    String lbrand;
    String lcolor;
    int lram;
    laptop(String b, String c, int r){
        lbrand=b;
        lcolor=c;
        lram=r;
    }
    void show(){
        System.out.println("brand="+lbrand);
        System.out.println("color="+lcolor);
        System.out.println("ram="+lram);
        System.out.println("------------------");
    }
    public static void main(String[] args){
        laptop l1=new laptop("HP","black",256);
        laptop l2=new laptop("DELL","silver",180);
        laptop l3=new laptop("APPLE","gold",512);
        l1.show();
        l2.show();
        l3.show();
    }
}
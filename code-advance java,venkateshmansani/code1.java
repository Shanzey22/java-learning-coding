class code1{
    int add(int a,int b)
    {
        int c=a+b;
        return c;
    }
    public static void main(String[] args) {
        code1  cd=new code1();
        int x=cd.add(445,34);
        System.out.println(x);
        int y=new code1().add(34,45);
        System.out.println(y);
    }
}
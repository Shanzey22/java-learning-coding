class Test{}
class Demo
{
    Test get()
    {
        return new Test();
    }
public static void main(String args[])
{
    Test t1=new Demo().get();
    Demo d=new Demo();
    Test t2=d.get();
}
}
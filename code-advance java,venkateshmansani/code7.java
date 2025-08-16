import java.time.*;

class Demo
{
    public static void main(String args[])
    {
        LocalDate ld=LocalDate.now();
        System.out.println(ld);
        LocalDate ld2=ld.plusDays(100);
        System.out.println(ld2);
        LocalDate ld3=ld.plusWeeks(10);
        System.out.println(ld3);
    }
}
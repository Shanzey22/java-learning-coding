public class StringBuilder {

    public StringBuilder(String tony) {
    }

   
    public static void main(String args[]){

        StringBuilder sb=new StringBuilder("hello");

        for(int i=0;i<sb.length()/2;i++){
            int front=i;
            int back=sb.length()-1-i;

            char frontChar=sb.charAt(front);
            char backChar=sb.charAt(back);

            sb.setCharAt(front,backChar);
            sb.setCharAt(back,frontChar);
        }

        System.out.println(sb);
    }

    private int length() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    private char charAt(int back) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    private void setCharAt(int front, char backChar) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
        }
        /* 
        StringBuilder sb=new StringBuilder("h");

        sb.append("e");//str=str +"e"
        sb.append("l");//str=str+"l"
        sb.append("o");
        System.out.println(sb.length());
        
    }    

    private void append(String e) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    private boolean length() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
        
        }
*/
import java.util.*;
public class validBracket {
   public static void main(String[] args) {
    Scanner sc =  new Scanner(System.in);
    String s =  sc.next();
    Stack<Character>st =  new Stack<>();
    for(int i =  0;i<s.length();i++){
        char ch = s.charAt(i);
        if(ch==')'){
            int count   = 0;
            char top = st.pop();
            while(top!='('){        
                count++;
                top = st.pop();
            }
            if(count<1){
                System.out.println("Duplicate Exit");   
                return;
            }
        } else{
            st.push(ch);
        }
    }
    System.out.println("No Duplicate Exit");
   } 
}

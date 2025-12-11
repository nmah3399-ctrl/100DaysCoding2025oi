public class Day95 {

    public static void main(String[] args) {
        angka(7);    
    }
    public static void angka(int bilangan){
        for(int i=1; i<=bilangan; i++){
            if(i % 2 == 0){
                System.out.println("angka genap = "+ i); 
            }else{
                System.out.println("angka ganjil = "+ i);
            }
        }   
    }
}

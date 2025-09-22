public class PojoDemo {
    public static void main(String arg[]){
        Bankaccount bankaccount=new Bankaccount();
        bankaccount.setNumber("101020");
        System.out.println(bankaccount.getNumber());
        }
    
}
class Bankaccount{ 
    private String number;
    public void setNumber(String Number){
        this.number = number;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    private String balance;

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

}
}

public class Test6 {
    public static void main(String[] args) {
        Employee2 e1 = new Employee2();
        Customer2 c1 = new Customer2();


        e1.setId(111);
        e1.setFirstname("Robert");
        e1.setLastname("Peterson");
        e1.setSalary(20000);
        c1.setId(101);
        c1.setFirstname("Jane");
        c1.setLastname("Smith");
        c1.setTel("0879208767");
        System.out.println(c1.getId() + " " + c1.getFirstname() + " " + c1.getLastname() + " " + c1.getTel());
        System.out.println(e1.getId() + " " + e1.getFirstname() + " " + e1.getLastname() + " " + e1.getSalary());
    }
}

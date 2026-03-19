public class Nhanvien {
    public static void main(String[] args) {

        Employee[] e = new Employee[5];

        e[0] = new FullTimeEmployee("E1","An",1000,200,50);
        e[1] = new FullTimeEmployee("2", "Binh", 1000, 150,30);
        e[2] = new PartTimeEmployee("3", "Chi", 150, 25);
        e[3] = new PartTimeEmployee("4", "Dung", 180, 18);
        e[4] = new FullTimeEmployee("5", "Hoa", 1200, 250,55);


        for(Employee x : e){
            System.out.println(x);
        }

        Employee max = e[0];

        for(Employee x : e){
            if(x.income() > max.income()){
                max = x;
            }
        }

        System.out.println("Income cao nhat: " + max);
    }
}
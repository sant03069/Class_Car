public class Actvidad1 {
public static void main(String[] args) {
    car f1 = new car();
    f1.Nationality = "Mexciana";
    f1.Brand = "Chevrolet";
    f1.Year = 2016;
    f1.showinfo();
    }
}

//   Atributos
class car{
    int Year;
    String Nationality;
    String Brand;

    //   Metodos
    public void showinfo() {
        System.out.println("Año:" + Year);
        System.out.println("Nacionalidad:" + Nationality);
        System.out.println("Marca" + Brand);
    }
}
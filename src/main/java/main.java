import boissons.Boisson;
import boissons.Espresso;
import decorateur.Caramel;
import decorateur.Chocolat;
import decorateur.Noisette;

public class main {
    public static void main(String[] args) {
        Boisson boisson;
        boisson=new Espresso();
        boisson=new Caramel(boisson);
        boisson=new Chocolat(boisson);
        boisson=new Noisette(boisson);
        boisson=new Chocolat(boisson);
        System.out.println(boisson.getDescription());
        System.out.println(boisson.cout());
    }
}

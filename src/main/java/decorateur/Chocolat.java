package decorateur;

import boissons.Boisson;

public class Chocolat extends DecorateurBoisson{

    public Chocolat(Boisson boisson) {
        super(boisson);
    }

    @Override
    public double cout() {
        return 2+boisson.cout();
    }

    @Override
    public String getDescription() {
        return boisson.getDescription()+" au chocolat";
    }
}

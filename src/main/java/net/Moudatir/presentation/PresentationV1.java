package net.Moudatir.presentation;

import net.Moudatir.dao.DaoImpl;
import net.Moudatir.metier.MetierImpl;

public class PresentationV1 {

    public static void main(String[] args) {

        DaoImpl d = new DaoImpl();

        MetierImpl metier = new MetierImpl(d);

        System.out.println("RES = " + metier.calcul());

    }
}
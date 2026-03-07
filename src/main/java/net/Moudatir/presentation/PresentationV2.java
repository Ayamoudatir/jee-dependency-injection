package net.Moudatir.presentation;

import net.Moudatir.dao.IDao;
import net.Moudatir.metier.IMetier;

import java.io.File;
import java.util.Scanner;

public class PresentationV2 {

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(new File("src/main/resources/config.txt"));

        String daoClassName = scanner.nextLine();

        Class cDao = Class.forName(daoClassName);

        IDao dao = (IDao) cDao.getDeclaredConstructor().newInstance();

        String metierClassName = scanner.nextLine();

        Class cMetier = Class.forName(metierClassName);

        IMetier metier =
                (IMetier) cMetier.getConstructor(IDao.class).newInstance(dao);

        System.out.println("RES = " + metier.calcul());

    }
}
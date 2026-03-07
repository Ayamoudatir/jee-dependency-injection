package net.Moudatir.dao;

public class DaoImpl implements IDao{

    @Override
    public double getData() {
        System.out.println("Version base de donnees");
        double date = 24;
        return date;
    }


}

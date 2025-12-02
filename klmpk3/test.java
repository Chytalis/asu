class mobil {

    public void cekSuara() {
        System.out.print("1 ");
    }

    public void mama(String suara) {
        System.out.println(suara); //Overloading
    }
}

class test {
    public static void main (String[]args) {
        mobil mobilModif = new mobil();
        mobilModif.cekSuara();
        mobilModif.mama("2");
    }
}
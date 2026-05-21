package dk.Vipro.hjk.eksamen.Interfaces;

import dk.Vipro.hjk.eksamen.Startup.Config;

public interface Cells {
    char getStatus(); //Cell kan fx have tegn ¤ ikke beskudt, X hit, O miss
    void setStatus(char s);
    String getLocation();
    void setNeighbours();
    Cells getNeighbours();
    int getr();
    int getc();
    void setConfig(Config c);
// grid kan formentlig laves nemmest med 2-D array første række og kolonner er border - så array skal være større.


}


//OOOOOØOOOOOO
//OOOOO*Ø.ØØØO
//OOOOOXO#OOØ

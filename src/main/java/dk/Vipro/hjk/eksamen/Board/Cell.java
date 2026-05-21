package dk.Vipro.hjk.eksamen.Board;

import dk.Vipro.hjk.eksamen.Interfaces.Cells;
import dk.Vipro.hjk.eksamen.Startup.Config;

public class Cell implements Cells {
    private Config config;
//    Cell North = null;
//    Cell East = null;
//    Cell West = null;
//    Cell South = null;
    char status = 'q';
    int r;
    int c;
    Cell (int r, int c) {
        this.r = r;
        this.c = c;
    }

    @Override
    public char getStatus() {
        return this.status;
    }

    @Override
    public void setStatus(char s) {
        this.status = s;
        return;
    }
    @Override
    public int getr(){
        return this.r;
    }

    @Override
    public int getc(){
        return this.c;
    }

    @Override
    public void setConfig(Config c) {
        this.config = c;
    }

    @Override
    public String getLocation() {
        String loc = new String(this.r+""+this.c);
        return loc;
    }

    @Override
    public void setNeighbours() {




    }

    @Override
    public Cells getNeighbours() {
        return null;
    }
}

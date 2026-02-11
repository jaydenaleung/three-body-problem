public class ThreeBodyProblem {
    public static void main(String[] args) {
        double F12,F23,F13,F21,F32,F31,FTx1,FTx2,FTx3,FTy1,FTy2,FTy3; // forces

        // Constants
        double m1 = 5.9720*Math.pow(10,24); // Earth
        double m2 = 6.4191*Math.pow(10,23); // Mars
        double m3 = 1.0244*Math.pow(10,26); // Neptune

        // Bodies
        Body b1 = new Body("Earth", m1);
        Body b2 = new Body("Mars", m2);
        Body b3 = new Body("Neptune", m3);

        // Main loop
        while (true) {
            // Compute forces by components
            // FTx1 = G*m1*((m2/((posx1-posx2)*(posx1-posx2))) + (m3/((posx1-posx3)*(posx1-posx3))));
            // FTx2 = G*m2*((m1/((posx2-posx1)*(posx2-posx1))) + (m3/((posx2-posx3)*(posx2-posx3))));
            // FTx3 = G*m3*((m1/((posx3-posx1)*(posx3-posx1))) + (m2/((posx3-posx2)*(posx3-posx2))));
            // FTy1 = G*m1*((m2/((posy1-posy2)*(posy1-posy2))) + (m3/((posy1-posy3)*(posy1-posy3))));
            // FTy2 = G*m2*((m1/((posy2-posy1)*(posy2-posy1))) + (m3/((posy2-posy3)*(posy2-posy3))));
            // FTy3 = G*m3*((m1/((posy3-posy1)*(posy3-posy1))) + (m2/((posy3-posy2)*(posy3-posy2))));

            // ax1 = FTx1/m1;
            // ax2 = FTx2/m2;
            // ax3 = FTx3/m3;
            // ay1 = FTy1/m1;
            // ay2 = FTy2/m2;
            // ay3 = FTy3/m3;

            // velx1 += ax1;
            // velx2 += ax2;
            // velx3 += ax3;
            // vely1 += ay1;
            // vely2 += ay2;
            // vely3 += ay3;

            // posx1 += velx1;
            // posx2 += velx2;
            // posx3 += velx3;
            // posy1 += vely1;
            // posy2 += vely2;
            // posy3 += vely3;

            // System.out.println("Body 1 Position: (" + posx1 + ", " + posy1 + ")");
            // System.out.println("Body 2 Position: (" + posx2 + ", " + posy2 + ")");
            // System.out.println("Body 3 Position: (" + posx3 + ", " + posy3 + ")");
            
            // Referesh rate
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            } //
        }
    }
}
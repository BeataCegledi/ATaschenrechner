import javax.swing.*;
import java.awt.*;
import java.awt.event.*; 

public class ATaschenrechner {

    private JFrame fenster;           // Das Hauptfenster
    private JLabel textLabel;         // Text anzeigen
    private JTextField eingabefeld, ausgabefeld, ergebnisfeld;   // Text eingeben, ausgeben
    private JButton bplus, bminus,bdiv, bmal, bgleich, bzuruck, bdel;   // Buttons zum Klicken
    double eingabe, ergebnis;

    public ATaschenrechner() { //Konstruktor
        ergebnis = 0;    
        guiErstellen();
        klickPlus();
        klickMinus();
        klickMal();
        klickDiv();
        klickZuruck();
        klickDel();
        klickGleich();
        enter();
  
    }

    private void guiErstellen() {
        //Hauptfernster erstellen
        fenster = new JFrame("Mein erster GUI-Taschenrechner");
        fenster.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fenster.setSize(500,600);
        fenster.setLayout(new BorderLayout());
        fenster.setLocationRelativeTo(null);
        //Titel erstellen
        textLabel = new JLabel("Willkommen zum GUI-Taschenrechner!");
        textLabel.setHorizontalAlignment(JLabel.CENTER); // Text zentrieren
        textLabel.setFont(new Font("Algerian", Font.BOLD, 20)); // Schriftart ändern
        //Eingabefeld erstellen
        eingabefeld = new JTextField("0", 20);
        eingabefeld.setFont(new Font("Comic Sans MS", Font.BOLD, 24));
        //Ausgabefeld erstellen
        ausgabefeld = new JTextField("0",24);
        ausgabefeld.setEditable(false); //  nur lesbar
        ausgabefeld.setHorizontalAlignment(JTextField.RIGHT); // rechtsbündig
        ausgabefeld.setFont(new Font("Algerian", Font.BOLD, 24));
        //Ergebnisfeld erstellen
        ergebnisfeld = new JTextField("0",24);
        ergebnisfeld.setEditable(false); //  nur lesbar
        ergebnisfeld.setHorizontalAlignment(JTextField.RIGHT); // rechtsbündig
        ergebnisfeld.setFont(new Font("Algerian", Font.BOLD, 24));
        ergebnisfeld.setBackground(new Color(200, 200, 255));
        //Knöpfe erstellen
        bplus = new JButton("+");
        bplus.setFont(new Font("Algerian", Font.BOLD, 24));
        bminus = new JButton("-");
        bminus.setFont(new Font("Algerian", Font.BOLD, 24));
        bdiv = new JButton("/");
        bdiv.setFont(new Font("Algerian", Font.BOLD, 24));
        bmal = new JButton("*");
        bmal.setFont(new Font("Algerian", Font.BOLD, 24));
        bgleich = new JButton("=");
        bgleich.setFont(new Font("Algerian", Font.BOLD, 24));
        bzuruck = new JButton("ZURÜCK");
        bzuruck.setFont(new Font("Algerian", Font.BOLD, 20));
        bdel = new JButton("DEL");
        bdel.setFont(new Font("Algerian", Font.BOLD, 22));


        //die Komponenten zum Fenster hinzufügen:
        JPanel controlPanel = new JPanel();
            controlPanel.setLayout(new GridLayout(4,1));
            controlPanel.add(textLabel);            
            controlPanel.add(eingabefeld);
            controlPanel.add(ausgabefeld);
            controlPanel.add(ergebnisfeld);        

        fenster.add(controlPanel, BorderLayout.NORTH);
        
        JPanel buttonPanel = new JPanel();
            buttonPanel.setLayout(new GridLayout(2, 4)); // 2 sor, 4 oszlop gombok
            buttonPanel.add(bplus);
            buttonPanel.add(bminus);
            buttonPanel.add(bdiv);
            buttonPanel.add(bmal);
            buttonPanel.add(bgleich);

            buttonPanel.add(bzuruck);
            buttonPanel.add(bdel);
        fenster.add(buttonPanel, BorderLayout.CENTER);   
        

        fenster.setVisible(true);//Sichtbarkeit       
    }

    private void textUber(String texte) {
        try{
            eingabe = Double.parseDouble(eingabefeld.getText()); //Liest ein un konvertiert den Test von dem Eingabefeld in double
            //String eingabe = eingabefeld.getText(); ->Liest den Text aus von GUIFeld und schriebt in den Variable
        } catch (NumberFormatException e) {       
    //        if (eingabe.trim().isEmpty()) { //es schneidet die leere charakters und prüft ob es leer ist
                JOptionPane.showMessageDialog(fenster, //Pop-Up Warning Fenster
                    "Bitte geben Sie einen ZAHL ein!",
                    "Warnung",
                    JOptionPane.WARNING_MESSAGE);
                return;  
        }
    ausgabefeld.setText(texte+String.valueOf(eingabe));

    eingabefeld.setText("");       // Eingabefeld leeren   
    }


    private void klickPlus(){
        bplus.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    textUber(ausgabefeld.getText()+" + "); // Methode wird aufgerufen    
                    ergebnis += eingabe;
                    ergebnisfeld.setText(String.valueOf(ergebnis));
                }
        });
    }

    private void klickMinus(){
        bminus.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    textUber(ausgabefeld.getText()+" - "); // Methode wird aufgerufen
                    ergebnis -= eingabe;
                    ergebnisfeld.setText(String.valueOf(ergebnis));
                }
        });
    }

    private void klickMal(){
        bmal.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    textUber(ausgabefeld.getText()+" * "); // Methode wird aufgerufen
                    ergebnis = ergebnis * eingabe;                    
                    ergebnisfeld.setText(String.valueOf(ergebnis));
                }
        });
    }

    private void klickDiv(){
        bdiv.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textUber(ausgabefeld.getText()+" / "); // Methode wird aufgerufen
                if (eingabe!=0) {
                    ergebnis = ergebnis / eingabe;                    
                    ergebnisfeld.setText(String.valueOf(ergebnis));
                } else {
                    JOptionPane.showMessageDialog(fenster, //Pop-Up Warning Fenster
                    "Division mit 0 ist nicht möglich!",
                    "Warnung",
                    JOptionPane.WARNING_MESSAGE);
                    eingabefeld.setText("");
                return;  
                }
            }    
        });
    }

    private void klickZuruck(){
        bzuruck.addActionListener(e -> {
            String text = eingabefeld.getText();
            if(text.length() > 0) {
                eingabefeld.setText(text.substring(0, text.length()-1));
            }
        });
    }
    private void klickDel(){
        bdel.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    ergebnis = 0;
                    eingabe=0;
                    ausgabefeld.setText("");
                    ergebnisfeld.setText("0");
                    eingabefeld.setText("");
                }
        });
    }

    private void enter(){ 
//eingabefeld.addActionListener(e -> textUber("")); → Eingabe tippen mit Enter drücken LAmbda Java 8 + !!
        eingabefeld.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textUber("");
                ergebnis = eingabe;
                ergebnisfeld.setText(String.valueOf(ergebnis));

            }

        });
    }

    private void klickGleich(){
        bgleich.addActionListener(e -> {
            eingabefeld.setText("");
          //  ausgabefeld.setText(ausgabefeld.getText()+" = ");
            ergebnisfeld.setText(String.valueOf(ergebnis));
            ergebnis = 0;
            eingabe = 0;
            ausgabefeld.setText("");
            });
        }

    public static void main(String[] args) {
        ATaschenrechner TR = new ATaschenrechner ();

    }
}

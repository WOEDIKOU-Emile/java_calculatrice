/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculatrice;
import javax.swing.*;
import java.awt.*;

/**
 *
 * @author ADMIN
 */
public class Calculatrice {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        JFrame fenetre = new JFrame();
        fenetre.setSize(600,500);
        fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        
        
        JPanel panel = new JPanel();
        fenetre.add(panel);
        panel.setBackground(Color.CYAN);
        fenetre.setVisible(true);
        
        
        JLabel lblNombre1 = new JLabel("Nombre 1 :");
        JTextField nombre1 = new JTextField(5);
        
        JLabel lblNombre2 = new JLabel("Nombre 2 :");
        JTextField nombre2 = new JTextField(5);
        
        panel.add(lblNombre1);
        panel.add(nombre1);
        panel.add(lblNombre2);
        panel.add(nombre2);
        
        JButton btnAdd = new JButton("Additionner");
        panel.add(btnAdd);
        
        JButton btnSous = new JButton("Soustraction");
        panel.add(btnSous);
        
        JButton btnMul = new JButton("Multiplication");
        panel.add(btnMul);
        
        JButton btnDiv = new JButton("Division");
        panel.add(btnDiv);
        
        
        
        JTextArea resultat = new JTextArea(4,8);
        panel.add(resultat);
        
        btnAdd.addActionListener(e -> {

            try {

                double nbr1 = Integer.parseInt(nombre1.getText());
                double nbr2 = Integer.parseInt(nombre2.getText());

                double somme = addition(nbr1, nbr2);

                resultat.setText(String.valueOf(somme));

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    null,
                    "Veuillez saisir uniquement des nombres");}
        });
            
            btnSous.addActionListener(i -> {

            try {

                double nbr1 = Integer.parseInt(nombre1.getText());
                double nbr2 = Integer.parseInt(nombre2.getText());

                double difference = soustraction(nbr1, nbr2);

                resultat.setText(String.valueOf(difference));

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    null,
                    "Veuillez saisir uniquement des nombres");
            }
        

            });
            
            btnMul.addActionListener(i -> {

            try {

                double nbr1 = Integer.parseInt(nombre1.getText());
                double nbr2 = Integer.parseInt(nombre2.getText());

                double produit = multiplication(nbr1, nbr2);

                resultat.setText(String.valueOf(produit));

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    null,
                    "Veuillez saisir uniquement des nombres");
            }
        

            });
            
            btnDiv.addActionListener(i -> {

            try {

                double nbr1 = Integer.parseInt(nombre1.getText());
                double nbr2 = Integer.parseInt(nombre2.getText());

                double quotient = division(nbr1, nbr2);

                resultat.setText(String.valueOf(quotient));

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    null,
                    "Veuillez saisir uniquement des nombres");
            }
        

            });
        
    }       
        
        
   
    public static double addition(double a, double b){
            return a + b;
        }
    
    public static double soustraction(double a, double b){
            return a - b;
        }
    
    public static double multiplication(double a, double b){
            return a * b;
        }
    
    public static double division(double a, double b){
            return a / b;
        }
}

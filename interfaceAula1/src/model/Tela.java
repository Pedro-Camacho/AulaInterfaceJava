package model;

import javax.swing.*;
import java.awt.*;

public class Tela {
    public String nometela;
    public int widthTela;
    public int heightTela;


    public Tela(String nometela, int widthTela, int heightTela) {
        this.nometela = nometela;
        this.widthTela = widthTela;
        this.heightTela = heightTela;
    }

    public void criarTela(){
        JFrame frame = new JFrame(this.nometela);
        frame.setSize(this.widthTela, this.heightTela);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel painel = new JPanel();
        painel.setLayout(new FlowLayout());
        JLabel nomeLabel =  new JLabel("Nome: ");
        JTextField nomeField =  new JTextField(20);

        JLabel comentarioLabel =  new JLabel("comentario: ");
        JTextArea comentarioArea =  new JTextArea(5,20);

        JCheckBox interesseAWS = new JCheckBox("Tem interesse em AWS?");
        JRadioButton radioSim =  new JRadioButton("Sim");
        JRadioButton radioNao =  new JRadioButton("Não");
        ButtonGroup grupo = new ButtonGroup();

        grupo.add(radioSim);
        grupo.add(radioNao);

        JButton enviarBotao = new JButton("Enviar");

        painel.add(nomeLabel);
        painel.add(nomeField);
        painel.add(comentarioLabel);
        painel.add(comentarioArea);
        painel.add(interesseAWS);
        painel.add(radioSim);
        painel.add(radioNao);
        painel.add(enviarBotao);
        frame.add(painel);
        frame.setVisible(true);
    }
}



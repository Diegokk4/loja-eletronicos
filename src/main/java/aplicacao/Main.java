package aplicacao;

import java.awt.EventQueue;
import visao.TelaListagemFrame;

public class Main {

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            TelaListagemFrame tela = new TelaListagemFrame();
            tela.setLocationRelativeTo(null);
            tela.setVisible(true);
        });
    }
}
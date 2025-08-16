package projetoeda;

import javax.swing.SwingUtilities;
    /**
     * Classe principal do programa que inicia a aplicação GUI.
     * Utiliza a biblioteca Swing para criar e exibir a interface gráfica de utilizador.
     */
public class MainProgram {
    /**
     * O ponto de entrada do programa.
     * Inicializa a interface gráfica de utilizador invocando o método `createAndShowGUI` da classe GUI_Json.
     *
     * @param args Argumentos passados para a linha de comando (não utilizados neste caso).
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                GUI_Json.createAndShowGUI();
            }
        });
    }
}
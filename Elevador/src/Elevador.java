public class Elevador {

    private int andarAtual;
    private boolean portaAberta;
    private final int TOTAL_ANDARES = 5;

    // Construtor
    public Elevador() {
        this.andarAtual = 0;
        this.portaAberta = false;
    }

    // porta aberta
    public void abrirPorta() {
        portaAberta = true;
        System.out.println("Porta aberta.");
    }

    // Fechar porta
    public void fecharPorta() {
        portaAberta = false;
        System.out.println("Porta fechada.");
    }

    // subir
    public void subir() {
        if (portaAberta) {
            System.out.println("Não pode subir com a porta aberta.");
            return;
        }

        if (andarAtual < TOTAL_ANDARES - 1) {
            andarAtual++;
            System.out.println("Subiu para o andar " + andarAtual);
        } else {
            System.out.println("Já está no último andar.");
        }
    }

    // descer
    public void descer() {
        if (portaAberta) {
            System.out.println("Não pode descer com a porta aberta.");
            return;
        }

        if (andarAtual > 0) {
            andarAtual--;
            System.out.println("Desceu para o andar " + andarAtual);
        } else {
            System.out.println("Já está no térreo.");
        }
    }

    // direto pra um andar
    public void irParaAndar(int andar) {
        if (portaAberta) {
            System.out.println("Feche a porta primeiro.");
            return;
        }

        if (andar < 0 || andar >= TOTAL_ANDARES) {
            System.out.println("Andar inválido. Escolha entre 0 e 4.");
            return;
        }

        while (andarAtual < andar) {
            subir();
        }

        while (andarAtual > andar) {
            descer();
        }
    }

    // andar atual
    public void mostrarAndarAtual() {
        System.out.println("Andar atual: " + andarAtual);
    }

    // alert porta aberta ou fechada
    public void statusPorta() {
        if (portaAberta) {
            System.out.println("Porta está aberta.");
        } else {
            System.out.println("Porta está fechada.");
        }
    }
}
import java.util.ArrayList;

    public static boolean apenasLetrasRobusto(String string) {
        return string != null
                && !string.trim().isEmpty() //Estou usando o isEmpty para evitar nome so com espaço.
                // Troquei o Character::isLetter pelo código abaixo, para permitir o espaço junto com as letras
                && string.chars().allMatch(c -> Character.isLetter(c) || c == ' ');
    }
// STATIC: significa que o metodo pertence à classe e não precisa criar objeto para usar.
// Adicionei o metodo static, para rodar dentro do main

    public static boolean validaNomeExemplo(String nome) {
        return apenasLetrasRobusto(nome);
    }

    void main() {

        ArrayList<String> nomes = new ArrayList<>();
        String continuar;

        do {
            String nome = IO.readln("Digite um nome para adicionar na lista: ");

            // VALIDAÇÃO (nova parte)
            if (validaNomeExemplo(nome)) {
                nomes.add(nome);
            } else {
                IO.println("Nome inválido, tente novamente.");
            }

            continuar = IO.readln("Deseja adicionar outro nome? (sim/nao): ");

        } while (continuar.equalsIgnoreCase("sim"));

        IO.println("Lista final de nomes:");

        for (String n : nomes) {
            IO.println(n);
        }
    }


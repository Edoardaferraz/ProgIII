import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class exercicio6 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Informe o caminho do diretório: ");
        String caminhoDir = leitor.nextLine();
        File diretorioAlvo = new File(caminhoDir);

        int escolha = 0;

        while (escolha != 6) {
            System.out.println("\n=== Organização de Diretório ===");
            System.out.println("1 - Verificar se o diretório existe");
            System.out.println("2 - Criar o diretório (se não existir)");
            System.out.println("3 - Listar arquivos e subdiretórios");
            System.out.println("4 - Exibir caminho absoluto e tamanho dos arquivos");
            System.out.println("5 - Criar um novo arquivo de texto no diretório");
            System.out.println("6 - Sair");
            System.out.print("Digite a opção: ");

            escolha = Integer.parseInt(leitor.nextLine());

            switch (escolha) {
                case 1:
                    if (diretorioAlvo.exists()) {
                        System.out.println("Resultado: o caminho informado existe.");
                    } else {
                        System.out.println("Resultado: o caminho informado ainda não existe.");
                    }
                    break;

                case 2:
                    if (diretorioAlvo.exists()) {
                        System.out.println("Aviso: o diretório já existe; nenhuma criação necessária.");
                    } else if (diretorioAlvo.mkdirs()) {
                        System.out.println("Sucesso: diretório criado em \"" + diretorioAlvo.getAbsolutePath() + "\".");
                    } else {
                        System.out.println("Falha: não foi possível criar o diretório.");
                    }
                    break;

                case 3:
                    if (!diretorioAlvo.isDirectory()) {
                        System.out.println("Erro: o caminho atual não corresponde a um diretório válido.");
                    } else {
                        File[] elementos = diretorioAlvo.listFiles();
                        if (elementos == null || elementos.length == 0) {
                            System.out.println("Resultado: o diretório está vazio.");
                        } else {
                            System.out.println("Conteúdo do diretório:");
                            for (File elemento : elementos) {
                                String tipo = elemento.isDirectory() ? "[DIR]" : "[ARQ]";
                                System.out.println("  " + tipo + " " + elemento.getName());
                            }
                        }
                    }
                    break;

                case 4:
                    if (!diretorioAlvo.isDirectory()) {
                        System.out.println("Erro: o caminho atual não corresponde a um diretório válido.");
                    } else {
                        System.out.println("Diretório base: " + diretorioAlvo.getAbsolutePath());
                        File[] elementos = diretorioAlvo.listFiles();
                        if (elementos == null || elementos.length == 0) {
                            System.out.println("Resultado: não há itens para exibir.");
                        } else {
                            for (File elemento : elementos) {
                                if (elemento.isFile()) {
                                    System.out.printf("  - %s | Tamanho: %d bytes%n",
                                            elemento.getAbsolutePath(), elemento.length());
                                }
                            }
                        }
                    }
                    break;

                case 5:
                    if (!diretorioAlvo.isDirectory()) {
                        System.out.println("Erro: o caminho atual não corresponde a um diretório válido.");
                    } else {
                        System.out.print("Informe o nome do novo arquivo (ex.: notas.txt): ");
                        String nomeNovoArquivo = leitor.nextLine();
                        File arquivoNovo = new File(diretorioAlvo, nomeNovoArquivo);

                        try {
                            if (arquivoNovo.createNewFile()) {
                                System.out.println("Sucesso: arquivo \"" + arquivoNovo.getName() + "\" criado.");
                            } else {
                                System.out.println("Aviso: o arquivo \"" + arquivoNovo.getName() + "\" já existe.");
                            }
                        } catch (IOException erroCriacao) {
                            System.out.println("Falha ao criar o arquivo: " + erroCriacao.getMessage());
                        }
                    }
                    break;

                case 6:
                    System.out.println("Encerrando gerenciador de diretório. Até mais!");
                    break;

                default:
                    System.out.println("Opção inválida. Escolha um número entre 1 e 6.");
                    break;
            }
        }

        leitor.close();
    }
}
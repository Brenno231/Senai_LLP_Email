import java.util.HashSet;
import java.util.Scanner;

public class Senai_LLP_Email {

    public static String emailValido(String s) {
        String nomeLocalValido = "";
        String quebra = "@";
        String emailLocal[] = s.split(quebra);
        String nomeLocal = emailLocal[0];
        String dominio = emailLocal[1];
        for (Character letra : nomeLocal.toCharArray()) {
            if (letra.equals('+')) {
                break;
            }
            if (!letra.equals('.')) {
                nomeLocalValido += letra;
            }
        }
        // Obs: Tinha feito uma validação de email, que retornava o email se ele tivesse o domínio .com
        // ,porém não consta isso na tarefa então deixei comentado
        
        // String validarDominio[] = dominio.split("\\.");
        // if (!validarDominio[validarDominio.length - 1].equals("com")) {
        //     return "O email não é válido";
        // } else {
        //     return nomeLocalValido + "@" + dominio;
        // }
            return nomeLocalValido + "@" + dominio;
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        HashSet<String> listaDeEmails = new HashSet<>();
        HashSet<String> listaDeEmailsValidado = new HashSet<>();
        while (true) {
            System.out.println("Digite um email válido ou ENTER para sair");
            listaDeEmails.add(ler.nextLine());
            if (listaDeEmails.contains("")) {
                break;
            }
        }
        for (String emails : listaDeEmails) {
            if (!emails.isEmpty()) {
                listaDeEmailsValidado.add(emailValido(emails));
            }
        }
        System.out.printf("Existem %d e-mail(s) que recebe(m) mensagem\nQue é(são): ",listaDeEmailsValidado.size());
        for (String emailsValidados : listaDeEmailsValidado) {
            System.out.println(emailsValidados + "; ");
        }
    }
}
package org.example;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);

    static String statusdoRobo = null, statusdoPrograma = null, statusdeComunicacao = null;
    static int rampa = 0, contadordePecas = 0;

    static final String[] CORES = {"Vermelha", "Verde", "Azul"};
    static int[] pecasPorCor = new int[CORES.length];

    static long ultimoRegistro = 0;
    static double ultimoCiclo = 0, somaCiclos = 0;
    static int totalCiclos = 0;

    static int acertos = 0;

    static ArrayList<String> logs = new ArrayList<>();

    static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm:ss");

    public static void main(String[] args) {

        int escolha;

        registrarLog("Sistema iniciado");

        do {
            System.out.println("\n============ MENU DE OPÇÕES DO ROBÔ ============");
            System.out.println("Hora: " + horaAtual());
            System.out.println("""
                    [1] Parada de Emergência
                    [2] Status do Robô
                    [3] Status do Programa
                    [4] Status de Comunicação
                    [5] Contador de peças
                    [6] Tempo de ciclo
                    [7] Taxa de acerto
                    [8] Peças por cor
                    [9] Logs do robô
                    """);

            escolha = input.nextInt();

            switch (escolha) {

                case 1:
                    paradaEmergencia();
                    break;

                case 2:
                    statusRobo();
                    break;

                case 3:
                    statusPrograma();
                    break;

                case 4:
                    statusComunicacao();
                    break;

                case 5:
                    contadorPecas();
                    break;

                case 6:
                    tempoCiclo();
                    break;

                case 7:
                    taxaAcerto();
                    break;

                case 8:
                    pecasPorCor();
                    break;

                case 9:
                    exibirLogs();
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (escolha != 1);
    }

    static String horaAtual() {
        return LocalTime.now().format(FORMATO_HORA);
    }

    static void registrarLog(String acao) {
        logs.add("[" + horaAtual() + "] " + acao);
    }

    static void paradaEmergencia() {
        statusdoRobo = "Parado (emergência)";
        statusdoPrograma = "Desabilitado";
        rampa = 0;
        registrarLog("PARADA DE EMERGÊNCIA acionada");

        System.out.println("*******************************");
        System.out.println("!!! PARADA DE EMERGÊNCIA !!!");
        System.out.println("Robô interrompido e programa desabilitado.");
        System.out.println("*******************************");
        System.out.println("Sistema encerrando!");
    }

    static void statusRobo() {

        if (statusdoRobo != null) {

            System.out.println("===============================");
            System.out.println("Status do Robô: " + statusdoRobo);

            if (statusdoRobo.equals("Em execução")) {
                System.out.println("Rampa " + rampa + " em execução");
            }

            System.out.println("===============================");

            System.out.println("Deseja mudar o status do robô?");
            System.out.println("[1] Sim\n[2] Não");

            int modificador = input.nextInt();

            if (modificador == 2) {
                return;
            }
        }

        System.out.println("Qual o estado do robô no momento?");
        System.out.println("[1] Em execução\n[2] Em repouso");

        int escolha = input.nextInt();

        switch (escolha) {

            case 1:
                statusdoRobo = "Em execução";

                System.out.println("Qual rampa está sendo utilizada?");
                rampa = input.nextInt();
                registrarLog("Robô em execução na rampa " + rampa);
                break;

            case 2:
                statusdoRobo = "Em repouso";
                rampa = 0;
                registrarLog("Robô em repouso");
                break;

            default:
                System.out.println("Opção inválida!");
                return;
        }

        System.out.println("===============================");
        System.out.println("Status do Robô: " + statusdoRobo);

        if (statusdoRobo.equals("Em execução")) {
            System.out.println("Rampa " + rampa + " em execução");
        }

        System.out.println("===============================\n");
    }

    static void statusPrograma() {

        int escolha;

        if (statusdoPrograma != null) {

            System.out.println("Status: " + statusdoPrograma);

            System.out.println("Deseja mudar o estado do programa de controle do robô?\n[1] Sim\n[2] Não");
            escolha = input.nextInt();

            if (escolha == 1) {
                System.out.println("O programa de controle do robô está:\n[1] Habilitado\n[2] Desabilitado");

                escolha = input.nextInt();

                switch (escolha) {
                    case 1:
                        statusdoPrograma = "Habilitado";
                        registrarLog("Programa de controle habilitado");
                        break;

                    case 2:
                        statusdoPrograma = "Desabilitado";
                        registrarLog("Programa de controle desabilitado");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }
            }

        } else {
            System.out.println("O programa de controle do robô está:\n[1] Habilitado\n[2] Desabilitado");
            escolha = input.nextInt();

            switch (escolha) {

                case 1:
                    statusdoPrograma = "Habilitado";
                    registrarLog("Programa de controle habilitado");
                    break;

                case 2:
                    statusdoPrograma = "Desabilitado";
                    registrarLog("Programa de controle desabilitado");
                    break;

                default:
                    System.out.println("Opção indisponivel.");
                    return;
            }
            System.out.println("Status: " + statusdoPrograma);
        }
    }

    static void statusComunicacao() {

        int escolha;

        if (statusdeComunicacao != null) {

            System.out.println("Status de comunicação: " + statusdeComunicacao);

        } else {

            System.out.println("O estado de conexão com o sistema está:\n[1] Online\n[2] Offline");

            escolha = input.nextInt();

            switch (escolha) {

                case 1:
                    statusdeComunicacao = "Online";
                    registrarLog("Comunicação Online");
                    break;

                case 2:
                    statusdeComunicacao = "Offline";
                    registrarLog("Comunicação Offline");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    static void contadorPecas() {

        System.out.println("===============================");
        System.out.println("Peças processadas até o momento: " + contadordePecas);
        System.out.println("===============================");

        System.out.println("Deseja cadastrar o processamento de mais uma peça?\n[1] Sim\n[2] Não");
        int escolha = input.nextInt();

        if (escolha != 1) {
            return;
        }

        System.out.println("Qual a cor da peça?");
        for (int i = 0; i < CORES.length; i++) {
            System.out.println("[" + (i + 1) + "] " + CORES[i]);
        }
        int cor = input.nextInt();

        if (cor < 1 || cor > CORES.length) {
            System.out.println("Opção inválida!");
            return;
        }

        System.out.println("A peça foi separada corretamente?\n[1] Sim\n[2] Não");
        int correta = input.nextInt();

        if (correta != 1 && correta != 2) {
            System.out.println("Opção inválida!");
            return;
        }

        contadordePecas++;
        pecasPorCor[cor - 1]++;
        if (correta == 1) {
            acertos++;
        }

        long agora = System.nanoTime();
        if (ultimoRegistro != 0) {
            ultimoCiclo = (agora - ultimoRegistro) / 1_000_000_000.0;
            somaCiclos += ultimoCiclo;
            totalCiclos++;
        }
        ultimoRegistro = agora;

        registrarLog("Peça " + CORES[cor - 1] + " processada" + (correta == 1 ? "" : " (separação incorreta)"));

        System.out.println("Peça registrada! Total: " + contadordePecas);
    }

    static void tempoCiclo() {

        System.out.println("===============================");

        if (totalCiclos == 0) {
            System.out.println("Tempo de ciclo indisponível (registre ao menos 2 peças).");
        } else {
            System.out.printf("Último tempo de ciclo: %.1f seg%n", ultimoCiclo);
            System.out.printf("Tempo de ciclo médio: %.1f seg/peça%n", somaCiclos / totalCiclos);
        }

        System.out.println("===============================");
    }

    static void taxaAcerto() {

        System.out.println("===============================");

        if (contadordePecas == 0) {
            System.out.println("Taxa de acerto indisponível (nenhuma peça processada).");
        } else {
            double taxa = (acertos * 100.0) / contadordePecas;
            System.out.printf("Taxa de acerto: %.1f%% (%d de %d peças)%n", taxa, acertos, contadordePecas);
        }

        System.out.println("===============================");
    }

    static void pecasPorCor() {

        System.out.println("===============================");
        System.out.println("Peças separadas por cor:");

        for (int i = 0; i < CORES.length; i++) {
            System.out.println(CORES[i] + ": " + pecasPorCor[i]);
        }

        System.out.println("===============================");
    }

    static void exibirLogs() {

        System.out.println("============ LOGS DO ROBÔ ============");

        if (logs.isEmpty()) {
            System.out.println("Nenhum evento registrado.");
        } else {
            for (String log : logs) {
                System.out.println(log);
            }
        }

        System.out.println("======================================");
    }

}
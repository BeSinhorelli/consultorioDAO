package MainDAO;

import ClassePaciente.Consultas;
import ClassePaciente.Medicos;
import ClassePaciente.Paciente;
import java.text.ParseException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class MainDAO {

    public static void main(String[] args) throws ParseException {

        ArrayList<Paciente> Agenda = new ArrayList<>();
        ArrayList<Medicos> agendamed = new ArrayList<>();
        ArrayList<Consultas> agendaconsul = new ArrayList<>();
        int op = 0, op2 = 0;
        do {
            try {
                op = Integer.parseInt(JOptionPane.showInputDialog(null, "Escolha:\n1-paciente\n2-medico\n3-consulta\n0-sair\nescreva:"));
                switch (op) {
                    case 1: {
                        do {
                            try {
                                op2 = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite\n1-inserir paciente\n2-listar pacientes\n3-procurar paciente especifico\n4-excluir paciente\n5-editar paciente\n0-sair\nescreva:"));
                                switch (op2) {
                                    case 2:
                                        Controle.listar(Agenda);
                                        break;
                                    case 1:
                                        Controle.Inserir();
                                        break;
                                    case 3:
                                        Controle.procurar();
                                        break;
                                    case 4:
                                        Controle.Excluir();
                                        break;
                                    case 5:
                                        Controle.editar();
                                        break;
                                    default:
                                        JOptionPane.showMessageDialog(null, "opção invalida!");
                                        break;
                                    case 0:
                                        JOptionPane.showMessageDialog(null, "clique ENTER ou no botão(OK) para sair");
                                        break;

                                }
                            } catch (Exception ee) {
                                JOptionPane.showMessageDialog(null, ee);
                            }
                        } while (op2 != 0);
                        op2 = 0;
                    }
                    break;
                    case 2: {
                        op2 = 0;
                        do {
                            try {
                                op2 = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite\n1-inserir medico\n2-listar medicos\n3-procurar medico especifico\n4-excluir medico\n5-editar medico\n0-sair\nescreva:"));
                                switch (op2) {
                                    case 2:
                                        Controlemed.listarmedico(agendamed);
                                        break;
                                    case 1:
                                        Controlemed.Inserir();
                                        break;
                                    case 3:
                                        Controlemed.procurar();
                                        break;
                                    case 4:
                                        Controlemed.Excluirmedico();
                                        break;
                                    case 5:
                                        Controlemed.Atualizarmedico();
                                        break;
                                    default:
                                        JOptionPane.showMessageDialog(null, "opção invalida!");
                                        break;
                                    case 0:
                                        JOptionPane.showMessageDialog(null, "clique ENTER ou no botão(OK) para sair");
                                        break;

                                }
                            } catch (Exception pp) {
                                JOptionPane.showMessageDialog(null, pp);
                            }
                        } while (op2 != 0);
                        op2 = 0;
                    }
                    break;
                    case 3: {
                        op2 = 0;
                        do {
                            try {
                                op2 = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite\n1-inserir consulta\n2-listar consultas\n3-procurar consulta especifica\n4-excluir consulta\n5-editar consulta\n0-sair\nescreva:"));
                                switch (op2) {
                                    case 2:
                                        ControleConsultas.listarFun(agendaconsul);
                                        break;
                                    case 1:
                                        ControleConsultas.inserir();
                                        break;
                                    case 3:
                                        ControleConsultas.procurar();
                                        break;
                                    case 4:
                                        ControleConsultas.excluirFun();
                                        break;
                                    case 5:
                                        ControleConsultas.atualizarFun();
                                        break;
                                    default:
                                        JOptionPane.showMessageDialog(null, "opção invalida!");
                                        break;
                                    case 0:
                                        JOptionPane.showMessageDialog(null, "clique ENTER ou no botão(OK) para sair");
                                        break;

                                }
                            } catch (Exception pp) {
                                JOptionPane.showMessageDialog(null, pp);
                            }
                        } while (op2 != 0);
                        op2 = 0;
                    }
                    break;
                    case 0: {
                        JOptionPane.showMessageDialog(null, "clique ENTER ou no botão(OK) para sair");
                    }
                    break;
                    default: {
                        JOptionPane.showMessageDialog(null, "opção invalida!");
                    }
                    break;
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e);
            }
        } while (op != 0);

    }
}

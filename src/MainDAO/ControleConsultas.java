package MainDAO;

import ClassePaciente.Consultas;
import MetodosDAO.ConsultasDAO;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.JOptionPane;
import java.sql.Time;

/**
 *
 * @author 291021
 */
public class ControleConsultas {
    
    public static void listarFun(ArrayList<Consultas> consultas) {
        try {
            ConsultasDAO funDAO = new ConsultasDAO();
            consultas = funDAO.listar();
        } catch (Exception ex) {
            System.out.println("problema");
        }
        String msg = "Lista de consultas: \n";
        int tamanho = consultas.size();
        Consultas consulta = new Consultas();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        if (tamanho == 0) {
            JOptionPane.showMessageDialog(null, "Nenhuma consulta salva");
        } else {
            for (int i = 0; i < tamanho; i++) {

                msg = msg + "ID_consulta: " + consultas.get(i).getID_consulta();
                msg = msg + "\nID_medico: " + consultas.get(i).getId_medico();
                msg = msg + "\nID_paciente: " + consultas.get(i).getId_paciente();
                msg = msg + "\nData: " + sdf.format(consultas.get(i).getData());
                msg = msg + "\nHora: " + consultas.get(i).getHora();
                if(consultas.get(i).getCompareceu()== '1'){
                    msg = msg + "\nCompareceu: Sim";
                } else{
                    msg = msg + "\nCompareceu: Não";
                }
                msg = msg + "\n___________________________________________________ \n";
            }
            JOptionPane.showMessageDialog(null, msg);
        }
    }

    public static void inserir() {

        Consultas consulta = new Consultas();
        
        consulta.setId_medico(Integer.parseInt(JOptionPane.showInputDialog("Digite o ID do médico: ")));
        consulta.setId_paciente(Integer.parseInt(JOptionPane.showInputDialog("Digite o ID do paciente: ")));
        DateFormat dtOutput = new SimpleDateFormat("dd/MM/yyyy");
        try {
            Date dt = dtOutput.parse(JOptionPane.showInputDialog("Digite a Data: "));
            consulta.setData(dt);
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(null, e);
        }
        DateFormat formato = new SimpleDateFormat("HH:mm:ss");
        try {
            Time hora = new java.sql.Time(formato.parse(JOptionPane.showInputDialog("Digite a hora no formato hh:mm:ss")).getTime());
            consulta.setHora(hora);
        } catch (Exception e) {
            System.out.println("Erro na conversão da hora");
        }
        consulta.setCompareceu(JOptionPane.showInputDialog("Digite se o paciente compareceu (0/1): ").charAt(0));
        while(consulta.getCompareceu() != '0' && consulta.getCompareceu() != '1'){
            consulta.setCompareceu(JOptionPane.showInputDialog("Inválido, o paciente compareceu? (0/1): ").charAt(0));
        }
        ConsultasDAO fdao = new ConsultasDAO();
        fdao.inserir(consulta);
    }

    public static void procurar() {

        int ID = 0;
        Consultas consulta = new Consultas();

        ID = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite o ID da consulta para localizar"));

        try {
            ConsultasDAO x = new ConsultasDAO();
            consulta = x.procurar(ID);
        } catch (Exception ex) {
            System.out.println("problema");
        }
        String msg = "Dados da consulta com ID indicado \n";

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        if (consulta == null) {
            JOptionPane.showMessageDialog(null, "Não encontrado !!");
        } else {
            msg = msg + "ID_consulta: " + consulta.getID_consulta();
            msg = msg + "\nID_medico: " + consulta.getId_medico();
            msg = msg + "\nID_paciente: " + consulta.getId_paciente();
            msg = msg + "\nData: " + sdf.format(consulta.getData());
            msg = msg + "\nHora: " + consulta.getHora();
            if(consulta.getCompareceu() == '1'){
                msg = msg + "\nCompareceu: Sim";
            } else{
                msg = msg + "\nCompareceu: Não";
            }
            msg = msg + "\n___________________________________________________ \n";
            JOptionPane.showMessageDialog(null, msg);
        }
    }

    public static void excluirFun() {
        Consultas consulta = new Consultas();
        ConsultasDAO fdao = new ConsultasDAO();
        int ID;
        ID = Integer.parseInt(JOptionPane.showInputDialog("Digite o código da consulta a excluir"));
        consulta = fdao.procurar(ID);
        if (consulta != null) {
            fdao.excluir(consulta);
            JOptionPane.showMessageDialog(null, "A consulta com o ID " + ID + " foi excluido com sucesso.");
        } else {
            JOptionPane.showMessageDialog(null, "A consulta com o ID " + ID + " não foi localizado.");
        }
    }

    public static void atualizarFun() {
        Consultas consulta = new Consultas();
        ConsultasDAO fdao = new ConsultasDAO();
        int ID;
        DateFormat dtOutput = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        ID = Integer.parseInt(JOptionPane.showInputDialog("Digite o ID da consulta a atualizar"));
        consulta = fdao.procurar(ID);
        if (consulta != null) {
            consulta.setId_medico(Integer.parseInt(JOptionPane.showInputDialog("Digite o ID do médico: ", consulta.getId_medico())));
            consulta.setId_paciente(Integer.parseInt(JOptionPane.showInputDialog("Digite o ID do paciente: ", consulta.getId_paciente())));
            try {
                Date dt = dtOutput.parse(JOptionPane.showInputDialog("Digite a Data: ", sdf.format(consulta.getData())));
                consulta.setData(dt);
            } catch (ParseException e) {
                JOptionPane.showMessageDialog(null, e);
            }
            DateFormat formato = new SimpleDateFormat("HH:mm:ss");
            try {
                Time hora = new java.sql.Time(formato.parse(JOptionPane.showInputDialog("Digite a hora no formato hh:mm:ss", consulta.getHora())).getTime());
                consulta.setHora(hora);
            } catch (Exception e) {
                System.out.println("Erro na conversão da hora");
            }
            consulta.setCompareceu(JOptionPane.showInputDialog("Digite se o paciente compareceu (0/1): ", consulta.getCompareceu()).charAt(0));
            while(consulta.getCompareceu() != '0' && consulta.getCompareceu() != '1'){
                consulta.setCompareceu(JOptionPane.showInputDialog("Inválido, o paciente compareceu? (0/1): ").charAt(0));
            }
            fdao.atualizar(consulta);
        } else {
            JOptionPane.showMessageDialog(null, "A consulta com o ID " + ID + " não foi localizado.");
        }
    }
}
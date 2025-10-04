
package MainDAO;

import ClassePaciente.Medicos;
import MetodosDAO.MedicoDAO;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.JOptionPane;


    public class Controlemed {

    public static void listarmedico(ArrayList<Medicos> Dados) {
        try {
            MedicoDAO x = new MedicoDAO();
            Dados = x.listar();
        } catch (Exception ex) {
            System.out.println("problema");
        }
        String msg = "Lista de Medicos do Dados \n";
        int tamanho = Dados.size();
        Medicos medico = new Medicos();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        if (tamanho == 0) {
            JOptionPane.showMessageDialog(null, "Agenda Vazia !!");
        } else {
            for (int i = 0; i < tamanho; i++) {
                msg = msg + "\n=======================================\n";
                msg = msg + "\n Posição: " + i+"\n" ; 
                msg = msg + "ID: " + Dados.get(i).getId() + "\n";
                msg = msg + "Nome:  " + Dados.get(i).getNome_med() + "\n";
                msg = msg + "Especialidade: " + Dados.get(i).getEspecialidade() + "\n";
                msg = msg + "Data de Nascimento: " + sdf.format(Dados.get(i).getDatanasc());
                msg = msg + "\nSexo:  " + Dados.get(i).getSexo() + "\n";
                msg = msg + "Telefone: " + Dados.get(i).getFone() + "\n";
               
              
            }
            JOptionPane.showMessageDialog(null, msg);
        }
    }
     public static void Inserir() {

        Medicos medico = new Medicos();
        medico.setNome_med(JOptionPane.showInputDialog(null, "Nome: "));
        medico.setEspecialidade(JOptionPane.showInputDialog(null, "Especialidade: "));
        DateFormat dtOutput = new SimpleDateFormat("dd/MM/yyyy");
        try {
            Date dt = dtOutput.parse(JOptionPane.showInputDialog("Digite a data de Nascimento"));
            medico.setDatanasc(dt);
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(null, e);
        }
        medico.setSexo(JOptionPane.showInputDialog("Digite o sexo").charAt(0));
        medico.setFone(JOptionPane.showInputDialog(null, "Telefone: "));
        
        MedicoDAO X = new MedicoDAO();

        X.inserir(medico);
    }
     
      public static void procurar() {

        int ID = 0;

       Medicos medico = new Medicos();

        ID = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite o ID do Medico para localizar"));
        try {

            MedicoDAO X = new MedicoDAO();
            medico = X.procurar(ID);

        } catch (Exception ex) {
            System.out.println("problema");
        }
        String msg = "Dados do Medico com ID indicado \n";

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        if (medico == null) {
            JOptionPane.showMessageDialog(null, "Não encontrado !!");
        } else {
             msg = msg + "=======================================\n";
                msg = msg + "ID: " + medico.getId() + "\n";
                msg = msg + "Nome: : " + medico.getNome_med() + "\n";
                msg = msg + "Especialidade: " + medico.getEspecialidade() + "\n";
                msg = msg + "Data de Nascimento: " + sdf.format(medico.getDatanasc());
                msg = msg + "\nSexo: " + medico.getSexo() + "\n";
                msg = msg + "Telefone: " + medico.getFone();
                msg = msg + "\n===========================================\n";
                JOptionPane.showMessageDialog(null,msg);
                
        }
    }
      
      public static void Excluirmedico() {

          Medicos medico = new Medicos();
          MedicoDAO X = new MedicoDAO();
        int id;
        id = Integer.parseInt(JOptionPane.showInputDialog("Digite o código do Medico para excluir"));
        medico = X.procurar(id);
        if (medico != null) {
            X.excluir(medico);
            JOptionPane.showMessageDialog(null, "O Medico com o codigo " + id + " foi excluida com sucesso.");
        } else {
            JOptionPane.showMessageDialog(null, "O Medico com o codigo " + id + " não foi localizada.");
        }
    }
      
      public static void Atualizarmedico() {
        Medicos medico = new Medicos();
        MedicoDAO X = new MedicoDAO();
        int id;
        DateFormat dtOutput = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        id = Integer.parseInt(JOptionPane.showInputDialog("Digite o código do Medico a atualizar"));
        medico = X.procurar(id);
        if (medico != null) {
            medico.setId(id);

        medico.setNome_med(JOptionPane.showInputDialog(null, "Nome: ",medico.getNome_med()));
        medico.setEspecialidade(JOptionPane.showInputDialog(null, "Especialidade: ",medico.getEspecialidade()));
          try {
                Date dt = dtOutput.parse(JOptionPane.showInputDialog(null, "Digite a data de Nascimento", sdf.format(medico.getDatanasc())));
                medico.setDatanasc(dt);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        medico.setSexo(JOptionPane.showInputDialog(null, "Digite o sexo", medico.getSexo()).charAt(0));
        medico.setFone(JOptionPane.showInputDialog(null, "Telefone: ",medico.getFone()));
        X.atualizar(medico);
        } else {
            JOptionPane.showMessageDialog(null, "O Medico com o codigo " + id + " não foi localizada.");
        }

    }
}


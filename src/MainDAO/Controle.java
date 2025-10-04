package MainDAO;
import ClassePaciente.Paciente;
import MetodosDAO.pacienteDAO;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;
import javax.swing.JOptionPane;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
public class Controle {

    public static void listar(ArrayList<Paciente> Agenda) {
        try {
            pacienteDAO x = new pacienteDAO();
            Agenda = x.listar();
        } catch (Exception ex) {
            System.out.println("problema");
        }
        String msg = "Lista de pacientes\n";
        int tamanho = Agenda.size();
        Paciente pessoa = new Paciente();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        if (tamanho == 0) {
            JOptionPane.showMessageDialog(null, "Agenda Vazia !!");
        } else {
            for (int i = 0; i < tamanho; i++) {

                msg += "\ncodigo: " + Agenda.get(i).getCodigo(); // msg = msg + ...
                msg += "\nNome: " + Agenda.get(i).getNome_pac();
                msg += "\nFone: " + Agenda.get(i).getFone();
                msg += "\nData de Nascimento: " + sdf.format(Agenda.get(i).getData_nasc());
                msg += "\nSexo: " + Agenda.get(i).getSexo();
                msg += "\n___________________________________________________";
            }
            JOptionPane.showMessageDialog(null, msg);
        }
    }
    public static void Inserir() {
        Paciente pessoa = new Paciente();
        try {
            pessoa.setNome_pac(JOptionPane.showInputDialog("Digite o nome do paciente"));
            do {
                pessoa.setSexo(JOptionPane.showInputDialog("Digite o sexo (m/f)").charAt(0));
            } while (pessoa.getSexo() != 'f' && pessoa.getSexo() != 'm' && pessoa.getSexo()!= 'F' && pessoa.getSexo() != 'M');
            DateFormat dtOutput = new SimpleDateFormat("dd/MM/yyyy");
            try {
                Date dt = dtOutput.parse(JOptionPane.showInputDialog("Digite a data de Nascimento"));
                pessoa.setData_nasc(dt);
            } catch (ParseException e) {
                JOptionPane.showMessageDialog(null, e);
            }
            pessoa.setFone(JOptionPane.showInputDialog("Digite o telefone"));
            pacienteDAO pdao = new pacienteDAO();
            pdao.inserir(pessoa);

        } catch (Exception ee) {
            JOptionPane.showMessageDialog(null, "erro de conversão");
        }
    }
    public static void procurar() {
        int codigo = 0;
        Paciente pessoa = new Paciente();

        codigo = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite o codigo do paciente para localizar"));

        try {
            pacienteDAO x = new pacienteDAO();
            pessoa = x.procurar(codigo);
        } catch (Exception ex) {
            System.out.println("problema");
        }
        String msg = "Dados do paciente com codigo indicado\n";

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        if (pessoa == null) {
            JOptionPane.showMessageDialog(null, "Paciente não encontrado!!");
        } else {
            msg += "\nCodigo: " + pessoa.getCodigo();
            msg += "\nNome: " + pessoa.getNome_pac();
            msg += "\nData de Nascimento: " + sdf.format(pessoa.getData_nasc());
            msg += "\nTelefone: " + pessoa.getFone();
            msg += "\nSexo: " + pessoa.getSexo();
            msg += "\n___________________________________________________ \n";
            JOptionPane.showMessageDialog(null, msg);
        }
    }

    public static void Excluir() {

        Paciente pessoa = new Paciente();
        pacienteDAO pdao = new pacienteDAO();
        int codigo;
        codigo = Integer.parseInt(JOptionPane.showInputDialog("Digite o código do paciente a excluir"));
        pessoa = pdao.procurar(codigo);
        if (pessoa != null) {
            pdao.excluir(pessoa);
            JOptionPane.showMessageDialog(null, "O paciente com o codigo " + codigo + " foi excluido com sucesso.");
        } else {
            JOptionPane.showMessageDialog(null, "O paciente com o codigo " + codigo + " não foi localizado.");
        }
    }

    public static void editar() throws ParseException {
        Paciente pessoa = new Paciente();
        pacienteDAO pdao = new pacienteDAO();
        int codigo;
        try {
            DateFormat dtOutput = new SimpleDateFormat("dd/MM/yyyy");
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            codigo = Integer.parseInt(JOptionPane.showInputDialog("Digite o código do paciente a atualizar"));
            pessoa = pdao.procurar(codigo);
            if (pessoa != null) {
                pessoa.setCodigo(codigo);
                pessoa.setNome_pac(JOptionPane.showInputDialog(null, "Digite o nome", pessoa.getNome_pac()));
                do {
                    pessoa.setSexo(JOptionPane.showInputDialog("Digite o sexo (m/f)", pessoa.getSexo()).charAt(0));
                } while (pessoa.getSexo() != 'f' && pessoa.getSexo() != 'm' && pessoa.getSexo()!= 'F' && pessoa.getSexo() != 'M');
                try {
                    Date dt = dtOutput.parse(JOptionPane.showInputDialog(null, "Digite a data de Nascimento", sdf.format(pessoa.getData_nasc())));
                    pessoa.setData_nasc(dt);
                } catch (ParseException e) {
                    JOptionPane.showMessageDialog(null, e);
                }
                pessoa.setFone(JOptionPane.showInputDialog(null, "Digite o telefone", pessoa.getFone()));

                pdao.atualizar(pessoa);

            } else {
                JOptionPane.showMessageDialog(null, "O paciente com o codigo " + codigo + " não foi localizado.");
            }

        } catch (Exception ee) {
            JOptionPane.showMessageDialog(null, "erro de conversão");
        }
    }
}

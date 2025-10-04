package MetodosDAO;

import ClassePaciente.Consultas;
import ConexaoDAO.conexaoDAO;
import java.sql.Connection;
import java.sql.Date;
import java.sql.Time;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author 291021
 */
public class ConsultasDAO {
    private Connection conn;

    public ConsultasDAO() {
        try {
            this.conn = conexaoDAO.getConnection();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro de conexão: " + ":\n" + e.getMessage());
        }
    }
    
    public ArrayList listar() {
        PreparedStatement ps = null;
        Connection connL = null;
        ResultSet rs = null;
        ArrayList consultas = new ArrayList();
        try {
            String SQL = "SELECT * FROM consultas";
            connL = this.conn;
            ps = connL.prepareStatement(SQL);
            rs = ps.executeQuery();
            while (rs.next()) {
                int ID_consulta = rs.getInt("ID_consulta");
                int id_medico = rs.getInt("id_medico");
                int id_paciente = rs.getInt("id_paciente");
                Date data = rs.getDate("data");
                Time hora = rs.getTime("hora");
                char compareceu;
                if (rs.getString("compareceu") == null) {
                    compareceu = ' ';
                } else {
                    compareceu = (rs.getString("compareceu")).charAt(0);
                }
                consultas.add(new Consultas(ID_consulta, id_medico, id_paciente, data, hora, 
                        compareceu));
            }
        } catch (SQLException sqle) {
            JOptionPane.showMessageDialog(null, "Erro ao listar consultas " + sqle);
        } finally {
            conexaoDAO.close(connL, ps);
        }
        return consultas;
    }

    public void inserir(Consultas consulta) {
        PreparedStatement ps = null;
        Connection connL = null;

        if (consulta == null) {
            JOptionPane.showMessageDialog(null, "O objeto consulta não pode ser nulo.");
        }
        try {
            String SQL = "INSERT INTO consultas (id_medico, id_paciente, data, hora"
                    + ", compareceu) values (?,?,?,?,?)";
            connL = this.conn;
            ps = connL.prepareStatement(SQL);
            ps.setInt(1, consulta.getId_medico());
            ps.setInt(2, consulta.getId_paciente());
            java.util.Date dataJAVA; 
            dataJAVA = consulta.getData();
            if (dataJAVA != null) {
                java.sql.Date dataSQL = new java.sql.Date(dataJAVA.getTime()); // Data da classe SQL
                ps.setDate(3, dataSQL);
            }
            else{
                java.sql.Date dataSQL = null ;
                ps.setDate(3, dataSQL );
            }
            ps.setTime(4, (Time) consulta.getHora());
            ps.setString(5, Character.toString(consulta.getCompareceu()));
            ps.executeUpdate();
        } catch (SQLException sqle) {
            JOptionPane.showMessageDialog(null, "Erro ao inserir um nova consulta" + sqle);
        } finally {
            conexaoDAO.close(connL, ps);
        }
    }

    public Consultas procurar(int ID_consulta) {
        PreparedStatement ps = null;
        Connection connL = null;
        ResultSet rs = null;
        Consultas consulta = new Consultas();
        consulta = null;
        try {
            String SQL = "SELECT * FROM consultas WHERE ID_consulta = ?";
            connL = this.conn;
            ps = connL.prepareStatement(SQL);
            ps.setInt(1, ID_consulta);
            rs = ps.executeQuery();
            while (rs.next()) {
//                int codigo = rs.getInt("codigo");
                int id_medico = rs.getInt("id_medico");
                int id_paciente = rs.getInt("id_paciente");
                Date data = rs.getDate("data");
                Time hora = rs.getTime("hora");
                char compareceu;
                if (rs.getString("compareceu") == null) {
                    compareceu = ' ';
                } else {
                    compareceu = (rs.getString("compareceu")).charAt(0);
                }
                consulta = new Consultas(ID_consulta, id_medico, id_paciente, data, hora, 
                        compareceu);
            }
        } catch (SQLException sqle) {
            JOptionPane.showMessageDialog(null, "Erro ao listar ferramentas " + sqle);
        } finally {
           // conexaoAulaDAO.close(connL, ps);
        }
        return consulta;
    }

    public void atualizar(Consultas consulta) {
        PreparedStatement ps = null;
        Connection connL = null;
        if (consulta == null) {
            JOptionPane.showMessageDialog(null, "O objeto consulta não pode ser nulo.");
        }
        try {
            String SQL = "UPDATE consultas set id_medico=?, id_paciente=?, data=?, hora=?, compareceu=? WHERE ID_consulta=?";
            connL = this.conn;
            ps = connL.prepareStatement(SQL);
            ps.setInt(1, consulta.getId_medico());
            ps.setInt(2, consulta.getId_paciente());
//            java.util.Date dataJAVA = consulta.getData();  // Data da classe Java Util
//            java.sql.Date dataSQL = new java.sql.Date(dataJAVA.getTime()); // Data da classe SQL
//            ps.setDate(4, dataSQL);
            java.util.Date dataJAVA; 
            dataJAVA = consulta.getData();
            if (dataJAVA != null) {
                java.sql.Date dataSQL = new java.sql.Date(dataJAVA.getTime()); // Data da classe SQL
                ps.setDate(3, dataSQL);
            }
            else{
                java.sql.Date dataSQL = null ;
                ps.setDate(3, dataSQL );
            }
            ps.setTime(4, (Time) consulta.getHora());
            ps.setString(5, Character.toString(consulta.getCompareceu()));
            ps.setInt(6, consulta.getID_consulta());
            ps.executeUpdate();
        } catch (SQLException sqle) {
            JOptionPane.showMessageDialog(null, "Erro ao editar consulta " + sqle);
        } finally {
            conexaoDAO.close(connL, ps);
        }
    }

    public void excluir(Consultas consulta) {
        PreparedStatement ps = null;
        Connection connL = null;
        if (consulta == null) {
            JOptionPane.showMessageDialog(null, "O objeto consulta não pode ser nulo.");
        }
        try {
            String SQL = "DELETE FROM consultas WHERE ID_consulta=?";
            connL = this.conn;
            ps = connL.prepareStatement(SQL);
            ps.setInt(1, consulta.getID_consulta());
            ps.executeUpdate();
        } catch (SQLException sqle) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir consulta " + sqle);
        } finally {
            conexaoDAO.close(connL, ps);
        }
    }
}
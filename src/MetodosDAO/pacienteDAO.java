/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package MetodosDAO;

import ClassePaciente.Paciente;
import ConexaoDAO.conexaoDAO;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class pacienteDAO {

    private Connection conn;

    public pacienteDAO() {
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
        ArrayList Agenda = new ArrayList();

        try {
            String SQL = "SELECT * FROM pacientes";
            connL = this.conn;

            ps = connL.prepareStatement(SQL);
            rs = ps.executeQuery();

            while (rs.next()) {
                int ID = rs.getInt("codigo");
                String nome_pac = rs.getString("nome_pac");
                char sexo;
                if (rs.getString("sexo") == null) {
                    sexo = ' ';
                } else {
                    sexo = (rs.getString("sexo")).charAt(0);
                }
                Date data_nasc = rs.getDate("data_nasc");
                String fone = rs.getString("fone");

                Agenda.add(new Paciente(ID, nome_pac, fone, data_nasc, sexo));

            }

        } catch (SQLException sqle) {
            JOptionPane.showMessageDialog(null, "Erro ao listar pacientes " + sqle);
        } finally {
            conexaoDAO.close(connL, ps);
        }

        return Agenda;
    }

    public void inserir(Paciente pessoa) {

        PreparedStatement ps = null;
        Connection connL = null;

        if (pessoa == null) {
            JOptionPane.showMessageDialog(null, "O objeto não pode ser nulo.");
        }
        try {
            String SQL = "INSERT INTO pacientes (nome_pac,fone,data_nasc,sexo) "
                    + "values (?,?,?,?)";

            connL = this.conn;
            ps = connL.prepareStatement(SQL);
            ps.setString(1, pessoa.getNome_pac());
            ps.setString(2, pessoa.getFone());
            java.util.Date dataJAVA = pessoa.getData_nasc();  // Data da classe Java Util
            java.sql.Date dataSQL = new java.sql.Date(dataJAVA.getTime()); // Data da classe SQL
            ps.setDate(3, dataSQL);
            ps.setString(4, Character.toString(pessoa.getSexo()));
            ps.executeUpdate();

        } catch (SQLException sqle) {
            JOptionPane.showMessageDialog(null, "Erro ao inserir um paciente " + sqle);
        } finally {
            conexaoDAO.close(connL, ps);
        }
    }

    public Paciente procurar(int ID) {
        PreparedStatement ps = null;
        Connection connL = null;
        ResultSet rs = null;
        Paciente pessoa = new Paciente();
        pessoa = null;

        try {
            String SQL = "SELECT * FROM pacientes WHERE codigo = ?";
            connL = this.conn;

            ps = connL.prepareStatement(SQL);
            ps.setInt(1, ID);
            rs = ps.executeQuery();

            while (rs.next()) {
                ID = rs.getInt("codigo");
                String nome_pac = rs.getString("nome_pac");
                char sexo;
                if (rs.getString("sexo") == null) {
                    sexo = ' ';
                } else {
                    sexo = (rs.getString("sexo")).charAt(0);
                }
                Date data_nasc = rs.getDate("data_nasc");
                String fone = rs.getString("fone");

                pessoa = new Paciente(ID, nome_pac, fone, data_nasc, sexo);

            }

        } catch (SQLException sqle) {
            JOptionPane.showMessageDialog(null, "Erro ao listar " + sqle);
        } finally {

            // conexaoAulaDAO.close(connL, ps);
        }

        return pessoa;
    }

    public void atualizar(Paciente pessoa) {
        PreparedStatement ps = null;
        Connection connL = null;
        if (pessoa == null) {
            JOptionPane.showMessageDialog(null, "O objeto não pode ser nulo.");
        }

        try {
            String SQL = "UPDATE pacientes set nome_pac=?, fone=?, data_nasc=?, sexo=? WHERE codigo=?";
            connL = this.conn;
            ps = connL.prepareStatement(SQL);
            ps.setString(1, pessoa.getNome_pac());
            ps.setString(2, pessoa.getFone());
            java.util.Date dataJAVA = pessoa.getData_nasc();  // Data da classe Java Util
            java.sql.Date dataSQL = new java.sql.Date(dataJAVA.getTime()); // Data da classe SQL
            ps.setDate(3, dataSQL);
            ps.setString(4, Character.toString(pessoa.getSexo()));
            ps.setInt(5, pessoa.getCodigo());
            ps.executeUpdate();

        } catch (SQLException sqle) {
            JOptionPane.showMessageDialog(null, "Erro ao editar paciente " + sqle);
        } finally {
            conexaoDAO.close(connL, ps);
        }
    }

    public void excluir(Paciente pessoa) {
        PreparedStatement ps = null;
        Connection connL = null;
        if (pessoa == null) {
            JOptionPane.showMessageDialog(null, "O objeto não pode ser nulo.");
        }

        try {
            String SQL = "DELETE FROM pacientes WHERE codigo=?";
            connL = this.conn;

            ps = connL.prepareStatement(SQL);
            ps.setInt(1, pessoa.getCodigo());
            ps.executeUpdate();
        } catch (SQLException sqle) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir paciente" + sqle);
        } finally {
            conexaoDAO.close(connL, ps);
        }
    }

}

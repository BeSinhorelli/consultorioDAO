package MetodosDAO;

import ClassePaciente.Medicos;
import ConexaoDAO.conexaoDAO;
import MainDAO.Controlemed;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class MedicoDAO {

    private Connection conn;

    public MedicoDAO() {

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
        ArrayList Dados = new ArrayList();

        try {
            String SQL = "SELECT * FROM medicos";
            connL = this.conn;

            ps = connL.prepareStatement(SQL);
            rs = ps.executeQuery();

            while (rs.next()) {

                int id = rs.getInt("id");
                String nome_med = rs.getString("nome_med");
                String especialidade = rs.getString("especialidade");
                Date data_nasc = rs.getDate("data_nasc");
                char sexo;
                if (rs.getString("sexo") == null) {
                    sexo = ' ';
                } else {
                    sexo = (rs.getString("sexo")).charAt(0);
                }
                String fone = rs.getString("fone");

                Dados.add(new Medicos(id, nome_med, especialidade, data_nasc, sexo, fone));

            }
        } catch (SQLException sqle) {
            JOptionPane.showMessageDialog(null, "Erro ao listar Dados " + sqle);
        } finally {
            conexaoDAO.close(connL, ps);
        }

        return Dados;
    }

    public void inserir(Medicos md) {

        PreparedStatement ps = null;
        Connection connL = null;

        if (md == null) {
            JOptionPane.showMessageDialog(null, "O objeto Medico não pode ser nulo.");
        }
        try {
            String SQL = "INSERT INTO medicos (nome_med, especialidade, data_nasc, sexo, fone)"
                    + "values (?,?,?,?,?)";
            connL = this.conn;
            ps = connL.prepareStatement(SQL);
            ps.setString(1, md.getNome_med());
            ps.setString(2, md.getEspecialidade());
            java.util.Date dataJAVA = md.getDatanasc();  // Data da classe Java Util
            java.sql.Date dataSQL = new java.sql.Date(dataJAVA.getTime()); // Data da classe SQL
            ps.setDate(3, dataSQL);
            ps.setString(4, Character.toString(md.getSexo()));
            ps.setString(5, md.getFone());

            ps.executeUpdate();

        } catch (SQLException sqle) {
            JOptionPane.showMessageDialog(null, "Erro ao inserir um novo Medico " + sqle);
        } finally {
            conexaoDAO.close(connL, ps);
        }
    }

    public Medicos procurar(int ID) {
        PreparedStatement ps = null;
        Connection connL = null;
        ResultSet rs = null;
        Medicos md = new Medicos();
        md = null;

        try {
            String SQL = "SELECT * FROM medicos WHERE id = ?";
            connL = this.conn;

            ps = connL.prepareStatement(SQL);
            ps.setInt(1,ID);
            rs = ps.executeQuery();

            while (rs.next()) {

                int id = rs.getInt("id");
                String nome_med = rs.getString("nome_med");
                String especialidade = rs.getString("especialidade");
                Date data_nasc = rs.getDate("data_nasc");
                char sexo;
                if (rs.getString("sexo") == null) {
                    sexo = ' ';
                } else {
                    sexo = (rs.getString("sexo")).charAt(0);
                }
                String fone = rs.getString("fone");

                md = new Medicos(id, nome_med, especialidade, data_nasc, sexo, fone);
            }

        } catch (SQLException sqle) {
            JOptionPane.showMessageDialog(null, "Erro ao listar Dados " + sqle);
        } finally {

        }

        return md;
    }

    public void atualizar(Medicos md) {

        PreparedStatement ps = null;
        Connection connL = null;

        if (md == null) {
            JOptionPane.showMessageDialog(null, "O objeto Medicos não pode ser nulo.");
        }

        try {
            String SQL = "UPDATE medicos set nome_med=?, especialidade=?, data_nasc=?, sexo=?, fone=? WHERE id=?";
            connL = this.conn;
            ps = connL.prepareStatement(SQL);
            ps.setString(1, md.getNome_med());
            ps.setString(2, md.getEspecialidade());
            java.util.Date dataJAVA = md.getDatanasc();  // Data da classe Java Util
            java.sql.Date dataSQL = new java.sql.Date(dataJAVA.getTime()); // Data da classe SQL
            ps.setDate(3, dataSQL);
            ps.setString(4, Character.toString(md.getSexo()));
            ps.setString(5, md.getFone());
            ps.setInt(6,md.getId());
            ps.executeUpdate();

        } catch (SQLException sqle) {
            JOptionPane.showMessageDialog(null, "Erro ao Atualizar o Medico " + sqle);
        } finally {
            conexaoDAO.close(connL, ps);
        }
    }

    public void excluir(Medicos md) {

        PreparedStatement ps = null;
        Connection connL = null;

        if (md == null) {
            JOptionPane.showMessageDialog(null, "O objeto Celular não pode ser nulo.");
        }

        try {
            String SQL = "DELETE FROM medicos WHERE id=?";
            connL = this.conn;

            ps = connL.prepareStatement(SQL);
            ps.setInt(1, md.getId());
            ps.executeUpdate();
        } catch (SQLException sqle) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir Medico " + sqle);
        } finally {
            conexaoDAO.close(connL, ps);
        }
    }
}

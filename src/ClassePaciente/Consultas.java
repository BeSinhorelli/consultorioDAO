package ClassePaciente;

import java.util.Date;
import java.sql.Time;

/**
 *
 * @author 291021
 */
public class Consultas{
    int ID_consulta;
    int id_medico;
    int id_paciente;
    Date data;
    Time hora;
    char compareceu;

    public int getID_consulta() {
        return ID_consulta;
    }

    public void setID_consulta(int ID_consulta) {
        this.ID_consulta = ID_consulta;
    }

    public int getId_medico() {
        return id_medico;
    }

    public void setId_medico(int id_medico) {
        this.id_medico = id_medico;
    }

    public int getId_paciente() {
        return id_paciente;
    }

    public void setId_paciente(int id_paciente) {
        this.id_paciente = id_paciente;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public Time getHora() {
        return hora;
    }

    public void setHora(Time hora) {
        this.hora = hora;
    }

    public char getCompareceu() {
        return compareceu;
    }

    public void setCompareceu(char compareceu) {
        this.compareceu = compareceu;
    }

    public Consultas() {
    }

    public Consultas(int id_medico, int id_paciente, Date data, Time hora, char compareceu) {
        this.id_medico = id_medico;
        this.id_paciente = id_paciente;
        this.data = data;
        this.hora = hora;
        this.compareceu = compareceu;
    }

    public Consultas(int ID_consulta, int id_medico, int id_paciente, Date data, Time hora, char compareceu) {
        this.ID_consulta = ID_consulta;
        this.id_medico = id_medico;
        this.id_paciente = id_paciente;
        this.data = data;
        this.hora = hora;
        this.compareceu = compareceu;
    }
}

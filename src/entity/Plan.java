package entity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "plan", catalog = "gr")
public class Plan implements java.io.Serializable {

    private Integer kodPlana;
    private String kod;
    private Date data;
    private String speciality;

    public Plan() {
    }

    public Plan(String kod, Date data) {
        this.kod = kod;
        this.data = data;
    }

    public Plan(String kod, Date data, String speciality) {
        this.kod = kod;
        this.data = data;
        this.speciality = speciality;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "KodPlana", unique = true, nullable = false)
    public Integer getKodPlana() {
        return kodPlana;
    }

    public void setKodPlana(Integer kodPlana) {
        this.kodPlana = kodPlana;
    }

    @Column(name = "Kod", unique = true, nullable = false, length = 50)
    public String getKod() {
        return kod;
    }

    public void setKod(String kod) {
        this.kod = kod;
    }

    @Temporal(TemporalType.DATE)
    @Column(name = "Data", nullable = false)
    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    @Column(name = "Speciality", length = 50)
    public String getSpeciality() {
        return speciality;
    }

    public void setSpeciality(String speciality) {
        this.speciality = speciality;
    }
}
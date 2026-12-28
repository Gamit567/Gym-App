package GYM.Backend.Entites;

import jakarta.persistence.*;

@Entity
@Table(name = "booking",
        uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "class_id"}))
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "class_id", nullable = false)
    private Classes classBooked;

    private boolean active = true;

    public Booking() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Classes getClassBooked() {
        return classBooked;
    }

    public void setClassBooked(Classes classBooked) {
        this.classBooked = classBooked;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
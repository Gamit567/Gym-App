package GYM.Backend.Entites;

import GYM.Backend.Enum.MembershipTypeEnum;
import jakarta.persistence.*;

import java.time.LocalDate;


@Entity
public class Membership {
    @Id
    @GeneratedValue
    private long id;
    private MembershipTypeEnum membershipType;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    private LocalDate length_days;
    private LocalDate days_end;
    public Membership() {
    }

    public Membership(long id, MembershipTypeEnum membershipType, User user, LocalDate length_days) {
        this.id = id;
        this.membershipType = membershipType;
        this.user = user;
        this.length_days = length_days;
        this.days_end = this.length_days.plusDays(30);
    }

    public long getId() {
        return id;
    }

    public LocalDate getDays_end() {
        return days_end;
    }

    public void setDays_end(LocalDate days_end) {
        this.days_end = days_end;
    }

    public void setId(long id) {
        this.id = id;
    }

    public MembershipTypeEnum getMembershipType() {
        return membershipType;
    }

    public void setMembershipType(MembershipTypeEnum membershipType) {
        this.membershipType = membershipType;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
    public LocalDate getLength_days() {
        return length_days;
    }

    public void setLength_days(LocalDate Length_days) {
        this.length_days = Length_days;
    }
}

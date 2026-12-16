package GYM.Backend.Entites;

import GYM.Backend.Enum.MembershipTypeEnum;
import jakarta.persistence.*;

@Entity
public class Membership {
    @Id
    @GeneratedValue
    private long id;
    private MembershipTypeEnum membershipType;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    private boolean membershipStatus;
    private int Length_days;

    public Membership() {
    }

    public Membership(long id, MembershipTypeEnum membershipType, User user, boolean membershipStatus, int length_days) {
        this.id = id;
        this.membershipType = membershipType;
        this.user = user;
        this.membershipStatus = membershipStatus;
        Length_days = length_days;
    }

    public long getId() {
        return id;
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

    public boolean isMembershipStatus() {
        return membershipStatus;
    }

    public void setMembershipStatus(boolean membershipStatus) {
        this.membershipStatus = membershipStatus;
    }

    public int getLength_days() {
        return Length_days;
    }

    public void setLength_days(int length_days) {
        Length_days = length_days;
    }
}

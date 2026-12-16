package GYM.Backend.Service;

import GYM.Backend.Entites.Membership;
import GYM.Backend.Entites.User;
import GYM.Backend.Enum.MembershipTypeEnum;
import GYM.Backend.Repositories.MembershipRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class MembershipService {
    private final MembershipRepository membershipRepository;

    public MembershipService(MembershipRepository membershipRepository) {
        this.membershipRepository = membershipRepository;
    }
    @Transactional
    public Membership createMembership(User user){
        Membership membership = new Membership();
        membership.setUser(user);
        membershipRepository.save(membership);
        return membership;
    }
    @Transactional
    public Membership findById(long id){
        return membershipRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("membership not found"));
    }

    @Transactional
    public Membership changetype(long id,MembershipTypeEnum type){
        Membership membership = membershipRepository.findById(id).orElseThrow(() -> new RuntimeException("membership not found"));
        if (type == membership.getMembershipType()){
            throw new RuntimeException(("this is your plan"));
        }
        else if (type == MembershipTypeEnum.none){
            membership.setLength_days(null);
            membership.setDays_end(null);
        }
        else{
            membership.setLength_days(LocalDate.now());
            membership.setDays_end((membership.getLength_days().plusDays(30)));
        }
        membership.setMembershipType(type);
        membershipRepository.save(membership);
        return membership;
    }
}

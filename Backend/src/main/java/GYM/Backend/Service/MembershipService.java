package GYM.Backend.Service;

import GYM.Backend.Entites.Membership;
import GYM.Backend.Repositories.MembershipRepository;
import org.springframework.stereotype.Service;

@Service
public class MembershipService {
    private final MembershipRepository membershipRepository;

    public MembershipService(MembershipRepository membershipRepository) {
        this.membershipRepository = membershipRepository;
    }

    public Membership createMembership(){
        Membership membership = new Membership();
        membershipRepository.save(membership);
        return membership;
    }

    public Membership findById(long id){
        return membershipRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("membership not found"));
    }
}

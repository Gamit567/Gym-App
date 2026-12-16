package GYM.Backend.Repositories;

import GYM.Backend.Entites.Membership;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MembershipRepository extends JpaRepository<Membership,Long> {
}

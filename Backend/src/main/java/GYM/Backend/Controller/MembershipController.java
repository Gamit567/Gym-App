package GYM.Backend.Controller;

import java.util.Map;

import GYM.Backend.Entites.Membership;
import GYM.Backend.Enum.MembershipTypeEnum;
import GYM.Backend.Service.MembershipService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/membership")
public class MembershipController {
    // this handles actual responses from the user,
    // the controller parses through inputs and uses the service to generate http responses.
    // controlls how the frontend will interact with the backend
    public MembershipService membershipService;

    public MembershipController(MembershipService membershipService){
        this.membershipService = membershipService;

    }

    @PostMapping("/createmembership/{user_id}")
    public ResponseEntity<Membership> createMembership(@PathVariable Long user_id){
        Membership membership = membershipService.createMembership(user_id);
        return ResponseEntity.ok(membership);
    }
    @GetMapping("/findmembership/{id}")
    public ResponseEntity<Membership> findMembership(@PathVariable long id){
        Membership membership = membershipService.findById(id);
        return ResponseEntity.ok(membership);
    }

    @PostMapping("/changetype")
    public ResponseEntity<Membership> changeType(@RequestBody Map<String, String> params){
        Long id = Long.valueOf(params.get("id"));
        MembershipTypeEnum type = MembershipTypeEnum.valueOf(params.get("type"));
        Membership membership =   membershipService.changetype(id, type);
        return ResponseEntity.ok(membership);

    }
    @GetMapping("/byuser/{user_id}")
    public ResponseEntity<Membership> findByUser(@PathVariable Long user_id) {
        Membership membership = membershipService.findByUserId(user_id);
        return ResponseEntity.ok(membership);
    }







}
package GYM.Backend.ServiceTest;

import GYM.Backend.Entites.Membership;
import GYM.Backend.Entites.User;
import GYM.Backend.Enum.MembershipTypeEnum;
import GYM.Backend.Repositories.MembershipRepository;
import GYM.Backend.Service.MembershipService;
import GYM.Backend.Service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class MembershipServiceTest {

    @Mock
    private MembershipRepository membershipRepository;

    private MembershipService membershipService;
    @Mock private UserService userService;
    private User user;
    private Membership membership;

    @BeforeEach
    public void setup() {
        membershipService = new MembershipService(membershipRepository,userService);
        user = new User("John", "Doe", 25, "jdoe", "hashed");

        membership = new Membership();
        membership.setUser(user);
        membership.setMembershipType(MembershipTypeEnum.none);
    }

    // picks any enum value that isn't "none", so the tests don't depend on your plan names
    private MembershipTypeEnum paidType() {
        return Arrays.stream(MembershipTypeEnum.values())
                .filter(t -> t != MembershipTypeEnum.none)
                .findFirst()
                .orElseThrow();
    }

    // ---------- createMembership ----------

    @Test
    public void createMembershipTest() {
        when(membershipRepository.save(any(Membership.class)))
                .thenAnswer(inv -> inv.getArgument(0));
        when(userService.findUserById(1L)).thenReturn(user);
        Membership result = membershipService.createMembership(1L);

        assertSame(user, result.getUser());

        ArgumentCaptor<Membership> captor = ArgumentCaptor.forClass(Membership.class);
        verify(membershipRepository).save(captor.capture());
        assertSame(user, captor.getValue().getUser());
    }


    @Test
    public void changetype_standard() {
        MembershipTypeEnum paid = paidType();
        when(membershipRepository.findById(1L)).thenReturn(Optional.of(membership));

        Membership result = membershipService.changetype(1L, MembershipTypeEnum.standard);

        assertEquals(paid, result.getMembershipType());
        assertEquals(LocalDate.now(), result.getLength_days());
        assertEquals(result.getLength_days().plusDays(30), result.getDays_end());
    }

    @Test
    public void changetype_None() {
        membership.setMembershipType(paidType());
        membership.setLength_days(LocalDate.now());
        membership.setDays_end(LocalDate.now().plusDays(30));
        when(membershipRepository.findById(1L)).thenReturn(Optional.of(membership));

        Membership result = membershipService.changetype(1L, MembershipTypeEnum.none);

        assertEquals(MembershipTypeEnum.none, result.getMembershipType());
        assertNull(result.getLength_days());
        assertNull(result.getDays_end());
    }

    @Test
    public void changetype_same() {
        membership.setMembershipType(paidType());
        when(membershipRepository.findById(1L)).thenReturn(Optional.of(membership));

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> membershipService.changetype(1L, paidType()));

        assertEquals("this is your plan", ex.getMessage());
        verify(membershipRepository, never()).save(any(Membership.class));
    }


}
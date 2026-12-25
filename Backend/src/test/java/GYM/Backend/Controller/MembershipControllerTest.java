package GYM.Backend.Controller;

import GYM.Backend.Entites.Membership;
import GYM.Backend.Enum.MembershipTypeEnum;
import GYM.Backend.Service.MembershipService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import tools.jackson.databind.ObjectMapper;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(MembershipController.class)
@WithMockUser
public class MembershipControllerTest {
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired private MockMvc mockMvc;
    @MockitoBean private MembershipService membershipService;

    private Membership membership;

    @BeforeEach
    public void setUp() {
        membership = new Membership();
        membership.setMembershipType(MembershipTypeEnum.none);
    }

    @Test
    public void createMembership() throws Exception {
        when(membershipService.createMembership(1L)).thenReturn(membership);

        mockMvc.perform(post("/membership/createmembership/1")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.membershipType").value("none"));
    }

    @Test
    public void findMembership() throws Exception {
        when(membershipService.findById(5L)).thenReturn(membership);

        mockMvc.perform(get("/membership/findmembership/5").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.membershipType").value("none"));
    }

    @Test
    public void setType() throws Exception{
        Map<String, String> params = new HashMap<>();
        params.put("id", String.valueOf(membership.getId()));
        params.put("type","standard");

        membership.setMembershipType(MembershipTypeEnum.standard);
        when(membershipService.changetype(0L, MembershipTypeEnum.standard)).thenReturn(membership);
        mockMvc.perform(
                        post("/membership/changetype")
                                .with(csrf())
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(params))
                                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.membershipType").value("standard"));
    }
    @Test
    public void findByUser_returnsMembership() throws Exception {
        membership.setMembershipType(MembershipTypeEnum.standard);
        membership.setLength_days(LocalDate.of(2026, 12, 1));
        membership.setDays_end(LocalDate.of(2026, 12, 31));
        when(membershipService.findByUserId(1L)).thenReturn(membership);

        mockMvc.perform(get("/membership/byuser/1")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.membershipType").value("standard"));
        verify(membershipService).findByUserId(1L);
    }
}
package com.forma.shop;
import org.junit.jupiter.api.Test;import org.springframework.beans.factory.annotation.Autowired;import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;import org.springframework.boot.test.context.SpringBootTest;import org.springframework.test.context.ActiveProfiles;import org.springframework.test.web.servlet.MockMvc;import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;import static org.springframework.http.MediaType.APPLICATION_JSON;
@SpringBootTest @AutoConfigureMockMvc @ActiveProfiles("test") class ShopApplicationTest {
 @Autowired MockMvc mvc;
 @Test void healthIsPublic() throws Exception {mvc.perform(get("/api/health")).andExpect(status().isOk()).andExpect(jsonPath("$.status").value("UP"));}
 @Test void customerCanRegisterAndReadCatalogue() throws Exception {
  mvc.perform(post("/api/auth/register").contentType(APPLICATION_JSON).content("{\"name\":\"Asha Rao\",\"email\":\"asha@example.com\",\"password\":\"StrongPass123\"}"))
   .andExpect(status().isCreated()).andExpect(jsonPath("$.token").isNotEmpty()).andExpect(jsonPath("$.user.role").value("CUSTOMER"));
  mvc.perform(get("/api/products")).andExpect(status().isOk()).andExpect(jsonPath("$.content").isArray());
 }
}

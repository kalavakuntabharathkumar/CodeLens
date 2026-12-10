package dev.codelens.api;

import dev.codelens.model.AnalysisProject;
import dev.codelens.service.AnalysisService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AnalysisController.class)
class AnalysisControllerTest {
    @Autowired MockMvc mvc;
    @MockBean AnalysisService service;

    @Test void rejectsMissingFields() throws Exception {
        mvc.perform(post("/api/analyses").contentType(MediaType.APPLICATION_JSON)
            .content("{\"name\":\"\",\"sourcePath\":\"\"}"))
            .andExpect(status().isBadRequest());
    }
}

package br.cefetrj.servlet;

import br.cefetrj.model.Professor;
import br.cefetrj.servlet.GenericServlet;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/professor")
public class ProfessorServlet extends GenericServlet<Professor> {

    @Override
    protected Professor preencherEntidade(HttpServletRequest request) {
    Professor professor = new Professor();
    String id = request.getParameter("id");
    if (id != null && !id.isEmpty()) {
        professor.setId(Integer.parseInt(id));
    }
    professor.setNome(request.getParameter("nome"));
    professor.setCpf(request.getParameter("cpf"));
    professor.setDiploma(request.getParameter("diploma"));
    return professor;
}
}
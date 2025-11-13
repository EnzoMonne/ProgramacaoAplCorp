package br.cefetrj.servlet;

import br.cefetrj.model.Disciplina;
import br.cefetrj.servlet.GenericServlet;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/disciplina")
public class DisciplinaServlet extends GenericServlet<Disciplina> {

    @Override
    protected Disciplina preencherEntidade(HttpServletRequest request) {
    Disciplina disciplina = new Disciplina();
    String id = request.getParameter("id");
    if (id != null && !id.isEmpty()) {
        disciplina.setId(Integer.parseInt(id));
    }
    disciplina.setNome(request.getParameter("nome"));
    disciplina.setCargaHoraria( Integer.parseInt(request.getParameter("cargaHoraria")));
    return disciplina;
}
}
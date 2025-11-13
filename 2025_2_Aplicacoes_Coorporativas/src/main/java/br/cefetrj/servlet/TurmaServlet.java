package br.cefetrj.servlet;

import br.cefetrj.model.Turma;
import br.cefetrj.servlet.GenericServlet;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/turma")
public class TurmaServlet extends GenericServlet<Turma> {

    @Override
    protected Turma preencherEntidade(HttpServletRequest request) {
    Turma turma = new Turma();
    String id = request.getParameter("id");
    if (id != null && !id.isEmpty()) {
        turma.setId(Integer.parseInt(id));
    }
    turma.setNome(request.getParameter("nome"));
    turma.setNumerodeAlunos(Integer.parseInt(request.getParameter("numerodeAlunos")));
    turma.setDisciplina(request.getParameter("disciplina"));
    return turma;
    }
}
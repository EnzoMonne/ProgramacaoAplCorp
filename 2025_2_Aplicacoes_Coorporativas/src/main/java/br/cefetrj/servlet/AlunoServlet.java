package br.cefetrj.servlet;

import br.cefetrj.model.Aluno;
import br.cefetrj.utils.DateUtils;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/aluno")
public class AlunoServlet extends GenericServlet<Aluno> {

    @Override
    protected Aluno preencherEntidade(HttpServletRequest request) {
    Aluno aluno = new Aluno();
    String id = request.getParameter("id");
    if (id != null && !id.isEmpty()) {
        aluno.setId(Integer.parseInt(id));
    }
    aluno.setNome(request.getParameter("nome"));
    aluno.setCpf(request.getParameter("cpf"));
    return aluno;
}
}
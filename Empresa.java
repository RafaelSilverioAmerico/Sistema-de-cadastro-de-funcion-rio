import java.util.*;

class Empresa {

	private ArrayList<Funcionario> funcionarios = new ArrayList<>();

	public void cadastrarFuncionario(Funcionario funcionario) {

		funcionarios.add(funcionario);
	}

	public void listarFuncionarios() {

		for(Funcionario f : funcionarios) {

			System.out.println(f);
		}
	}

	public Funcionario buscarFuncionario(int matricula) {

		for(Funcionario f : funcionarios) {

			if(f.getMatricula() == matricula) {

				return f;
			}
		}
		return null;
	}

	public void removerFuncionario(int matricula) {

		for(Funcionario f : funcionarios) {

			if(f.getMatricula() == matricula) {

				funcionarios.remove(f);
				break;
			}
		}
	}
	

}
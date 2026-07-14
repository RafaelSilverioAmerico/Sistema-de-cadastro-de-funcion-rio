import java.util.Scanner;

class Main {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
        Empresa empresa = new Empresa();

        int opcao = 0;

        while (opcao != 6) {

        	System.out.println(" 1 - Cadastrar funcionário ");
        	System.out.println(" 2 - Listar funcionários ");
        	System.out.println(" 3 - Buscar funcionário ");
        	System.out.println(" 4 - Remover funcionário ");
        	System.out.println(" 5 - Aumentar salário ");
        	System.out.println(" 6 - Sair ");
        	System.out.println("");
        	System.out.println(" Escolha um opção: ");
        	opcao = scan.nextInt();


        	switch(opcao) {

        	case 1:

        		scan.nextLine();
        		System.out.print(" Nome do funcionario: ");
        		String nome = scan.nextLine();

        		System.out.print(" Matricula do funcionario: ");
        		int matricula = scan.nextInt();

        		scan.nextLine();
        		System.out.print(" Cargo do funcionario: ");
        		String cargo = scan.nextLine();

        		System.out.print(" Salario do funcionario: ");
        		double salario = scan.nextDouble();

        		Funcionario funcionario = new Funcionario(nome, matricula, cargo, salario);
        		empresa.cadastrarFuncionario(funcionario);

        		System.out.println(" Funcionario cadastrado com sucesso! ");
        		break;

        	case 2:

        		scan.nextLine();
        		empresa.listarFuncionarios();
        		break;

        	case 3:

        		System.out.println(" Matricula do funcionario: ");
        		int funMatricula = scan.nextInt();

        		Funcionario encontrarFunc = empresa.buscarFuncionario(funMatricula);

        		if(encontrarFunc != null) {
        			System.out.println(encontrarFunc);
        		}
        		else {

        			System.out.println(" Funcionario não encontrado: ");
        		}
        		break;

        	case 4:

        		scan.nextLine();
        		System.out.println(" Numero da matricula: ");
        		int remover = scan.nextInt();

        		empresa.removerFuncionario(remover);
        		break;
        	

        	case 5:
                  
                scan.nextLine();  
        		System.out.print(" Numero da matricula: ");
        		int nMatricula = scan.nextInt();

        		Funcionario encontrarF = empresa.buscarFuncionario(nMatricula);

        		if(encontrarF != null) {

        			System.out.println(" Percentual de aumento: ");
        			double percentual = scan.nextDouble();

        			encontrarF.aumentarSalario(percentual);

        			System.out.println("Novo salario: " + encontrarF.getSalario());
        		}
        		break;

        	case 6:

        		System.out.println(" Saindo do sistema...");
        		break;

        	default:

        		System.out.println(" Numero Invalido tente de 1 A 6");
            }
        }
	}
}
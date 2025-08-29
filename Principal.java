import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class Principal {
    private static final BigDecimal SALARIO_MINIMO = new BigDecimal("1212.00");
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DecimalFormat CURRENCY_FORMATTER;
    
    static {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setGroupingSeparator('.');
        symbols.setDecimalSeparator(',');
        CURRENCY_FORMATTER = new DecimalFormat("#,##0.00", symbols);
    }
    
    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();
        
        // 3.1 - Inserir todos os funcionários
        System.out.println("=== 3.1 - Inserindo funcionários ===");
        inserirFuncionarios(funcionarios);
        System.out.println("Funcionários inseridos com sucesso!\n");
        
        // 3.2 - Remover o funcionário "João"
        System.out.println("=== 3.2 - Removendo funcionário João ===");
        removerFuncionario(funcionarios, "João");
        System.out.println("Funcionário João removido com sucesso!\n");
        
        // 3.3 - Imprimir todos os funcionários
        System.out.println("=== 3.3 - Lista de funcionários ===");
        imprimirFuncionarios(funcionarios);
        
        // 3.4 - Aplicar 10% de aumento
        System.out.println("=== 3.4 - Aplicando aumento de 10% ===");
        aplicarAumento(funcionarios, new BigDecimal("0.10"));
        System.out.println("Aumento aplicado com sucesso!\n");
        
        // 3.5 e 3.6 - Agrupar por função e imprimir
        System.out.println("=== 3.5/3.6 - Funcionários agrupados por função ===");
        Map<String, List<Funcionario>> funcionariosPorFuncao = agruparPorFuncao(funcionarios);
        imprimirFuncionariosAgrupados(funcionariosPorFuncao);
        
        // 3.8 - Funcionários que fazem aniversário nos meses 10 e 12
        System.out.println("=== 3.8 - Aniversariantes dos meses 10 e 12 ===");
        imprimirAniversariantes(funcionarios, Arrays.asList(10, 12));
        
        // 3.9 - Funcionário com maior idade
        System.out.println("=== 3.9 - Funcionário mais velho ===");
        imprimirFuncionarioMaisVelho(funcionarios);
        
        // 3.10 - Lista em ordem alfabética
        System.out.println("=== 3.10 - Funcionários em ordem alfabética ===");
        imprimirFuncionariosOrdemAlfabetica(funcionarios);
        
        // 3.11 - Total dos salários
        System.out.println("=== 3.11 - Total dos salários ===");
        imprimirTotalSalarios(funcionarios);
        
        // 3.12 - Salários mínimos por funcionário
        System.out.println("=== 3.12 - Salários mínimos por funcionário ===");
        imprimirSalariosMinimos(funcionarios);
    }
    
    private static void inserirFuncionarios(List<Funcionario> funcionarios) {
        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));
    }
    
    private static void removerFuncionario(List<Funcionario> funcionarios, String nome) {
        funcionarios.removeIf(funcionario -> funcionario.getNome().equals(nome));
    }
    
    private static void imprimirFuncionarios(List<Funcionario> funcionarios) {
        for (Funcionario funcionario : funcionarios) {
            System.out.printf("Nome: %s, Data Nascimento: %s, Salário: R$ %s, Função: %s%n",
                    funcionario.getNome(),
                    funcionario.getDataNascimento().format(DATE_FORMATTER),
                    CURRENCY_FORMATTER.format(funcionario.getSalario()),
                    funcionario.getFuncao());
        }
        System.out.println();
    }
    
    private static void aplicarAumento(List<Funcionario> funcionarios, BigDecimal percentualAumento) {
        for (Funcionario funcionario : funcionarios) {
            BigDecimal novoSalario = funcionario.getSalario()
                    .multiply(BigDecimal.ONE.add(percentualAumento))
                    .setScale(2, RoundingMode.HALF_UP);
            funcionario.setSalario(novoSalario);
        }
    }
    
    private static Map<String, List<Funcionario>> agruparPorFuncao(List<Funcionario> funcionarios) {
        return funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));
    }
    
    private static void imprimirFuncionariosAgrupados(Map<String, List<Funcionario>> funcionariosPorFuncao) {
        for (Map.Entry<String, List<Funcionario>> entry : funcionariosPorFuncao.entrySet()) {
            System.out.println("Função: " + entry.getKey());
            for (Funcionario funcionario : entry.getValue()) {
                System.out.printf("  - %s, Data Nascimento: %s, Salário: R$ %s%n",
                        funcionario.getNome(),
                        funcionario.getDataNascimento().format(DATE_FORMATTER),
                        CURRENCY_FORMATTER.format(funcionario.getSalario()));
            }
            System.out.println();
        }
    }
    
    private static void imprimirAniversariantes(List<Funcionario> funcionarios, List<Integer> meses) {
        List<Funcionario> aniversariantes = funcionarios.stream()
                .filter(funcionario -> meses.contains(funcionario.getDataNascimento().getMonthValue()))
                .collect(Collectors.toList());
        
        for (Funcionario funcionario : aniversariantes) {
            System.out.printf("Nome: %s, Data Nascimento: %s%n",
                    funcionario.getNome(),
                    funcionario.getDataNascimento().format(DATE_FORMATTER));
        }
        System.out.println();
    }
    
    private static void imprimirFuncionarioMaisVelho(List<Funcionario> funcionarios) {
        Funcionario maisVelho = funcionarios.stream()
                .min(Comparator.comparing(Funcionario::getDataNascimento))
                .orElse(null);
        
        if (maisVelho != null) {
            int idade = Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears();
            System.out.printf("Nome: %s, Idade: %d anos%n", maisVelho.getNome(), idade);
        }
        System.out.println();
    }
    
    private static void imprimirFuncionariosOrdemAlfabetica(List<Funcionario> funcionarios) {
        funcionarios.stream()
                .sorted(Comparator.comparing(Funcionario::getNome))
                .forEach(funcionario -> 
                    System.out.printf("Nome: %s, Data Nascimento: %s, Salário: R$ %s, Função: %s%n",
                            funcionario.getNome(),
                            funcionario.getDataNascimento().format(DATE_FORMATTER),
                            CURRENCY_FORMATTER.format(funcionario.getSalario()),
                            funcionario.getFuncao()));
        System.out.println();
    }
    
    private static void imprimirTotalSalarios(List<Funcionario> funcionarios) {
        BigDecimal total = funcionarios.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        System.out.printf("Total dos salários: R$ %s%n", CURRENCY_FORMATTER.format(total));
        System.out.println();
    }
    
    private static void imprimirSalariosMinimos(List<Funcionario> funcionarios) {
        for (Funcionario funcionario : funcionarios) {
            BigDecimal salariosMinimos = funcionario.getSalario()
                    .divide(SALARIO_MINIMO, 2, RoundingMode.HALF_UP);
            System.out.printf("%s ganha %.2f salários mínimos%n",
                    funcionario.getNome(),
                    salariosMinimos);
        }
        System.out.println();
    }
}
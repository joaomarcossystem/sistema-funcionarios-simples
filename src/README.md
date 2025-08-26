# Sistema de Funcionários em Java

Este é um projeto de estudo em Java que demonstra o uso de **POO (Programação Orientada a Objetos)**, **classes abstratas**, **herança** e **métodos polimórficos**.

## Funcionalidades

- Classe abstrata `Funcionario` com atributos e métodos comuns.
- Classes concretas `Gerente` e `Estagiario` que herdam de `Funcionario`.
- Cálculo de salário específico para cada tipo de funcionário.
- Exibição de dados dos funcionários.

## Como executar

1. Clone o repositório:
```bash
git clone https://github.com/seu-usuario/nome-do-repositorio.git
```
 
2. Abra o projeto no IntelliJ IDEA.
3. Execute a classe `Main` para testar as funcionalidades.

### Exemplo de uso no Main

```java
public class Main {
    public static void main(String[] args) {
        Gerente g = new Gerente("João", "123.456.789-00", 8000, "TI");
        Estagiario e = new Estagiario("Maria", "987.654.321-00", 1500);

        g.calcularSalario();
        e.calcularSalario();

        g.exibirDados();
        e.exibirDados();
    }
}
```

## Estrutura do projeto

```
src/
 └── Main.java
 └── Funcionario.java
 └── Gerente.java
 └── Estagiario.java
```

## Autor

João Marcos Moura Miranda de Sá

## Licença

MIT License
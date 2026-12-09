# Estudos em Java

Repositório com exercícios de aprendizagem em Java, incluindo orientação a objetos, classes, construtores, encapsulamento, métodos e entrada de dados pelo terminal.

## Conteúdo

### `codigoEstudos`

Exemplo de cadastro e consulta de produtos de uma loja.

- Classe `LojaChina` com atributos privados.
- Construtor com validação dos dados.
- Verificação de disponibilidade e regra demonstrativa de desconto.
- Operações simples para adicionar e retirar unidades do estoque.
- Exibição dos dados do produto.

### `PrimeiroTrabalhoJava`

Exercício introdutório com a classe `Funcionario`, atributos privados, construtor, getters e uma regra simples para verificar situação do funcionário.

### `PrimeiroTrabalhoJava/terceiroTrabalho`

Exercício de orientação a objetos com cadastro e exibição de eventos, incluindo valor, localização, carga horária e situação das vagas. A interface utiliza `JOptionPane` para apresentar uma mensagem.

## Tecnologias

- Java
- JDK
- Swing (`JOptionPane`, no exercício de eventos)

## Como executar

É necessário ter o JDK instalado.

**Produto / estoque**

Na raiz do repositório:

```bash
javac -d out codigoEstudos/*.java
java -cp out codigoEstudos.Main
```

**Exercício de funcionário**

```bash
javac -d out-funcionario PrimeiroTrabalhoJava/*.java
java -cp out-funcionario Main
```

**Exercício de eventos**

```bash
javac -d out-eventos PrimeiroTrabalhoJava/terceiroTrabalho/*.java
java -cp out-eventos terceiroTrabalho.Main
```

No Windows, se o terminal não aceitar a barra `/` nos caminhos, use a barra invertida `\\`.

## Melhorias nesta versão

- Validação de campos obrigatórios, preço e quantidade no cadastro de produtos.
- Métodos para adicionar e retirar itens do estoque, sem permitir quantidades inválidas.
- Formatação do preço no padrão brasileiro.
- Documentação dos exercícios e comandos de compilação.

## Observação

A regra de desconto acima de R$ 100 é apenas uma regra didática do exercício, não uma política comercial real. Os exercícios são independentes e têm objetivos de aprendizagem diferentes.

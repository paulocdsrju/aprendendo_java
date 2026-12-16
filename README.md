<div align="center">

# Java | Primeiros passos

**Fundamentos de programação e evolução prática**

![Java](https://img.shields.io/badge/Linguagem-Java-E76F00?style=flat-square) ![Console](https://img.shields.io/badge/Interface-Console-334155?style=flat-square) ![Licença MIT](https://img.shields.io/badge/Licen%C3%A7a-MIT-15803D?style=flat-square)

</div>

---

## Visão geral

Registro do início dos meus estudos em Java, iniciado com o propósito de transformar o aprendizado teórico em prática constante. O repositório reúne exercícios introdutórios e documenta minha evolução na construção de soluções simples.

## Conteúdo

| Arquivo | Descrição | Situação |
| :--- | :--- | :--- |
| [CalculadoraIMC.java](CalculadoraIMC.java) | Calcula o IMC a partir de peso e altura e exibe uma classificação. | Exercício educacional |
| [AgendaContatos.java](AgendaContatos.java) | Adiciona, lista e busca contatos no terminal. | Exercício educacional |

## Conceitos praticados

- Variáveis e tipos numéricos
- Entrada e saída de dados com `Scanner`
- Operadores aritméticos e estruturas condicionais
- Formatação de resultados no terminal

## Como executar

É necessário ter um JDK instalado e os comandos `java` e `javac` disponíveis no terminal.

```bash
git clone https://github.com/paulocdsrju/aprendendo_java.git
cd aprendendo_java
javac -encoding UTF-8 CalculadoraIMC.java
java CalculadoraIMC
```

Informe o peso em quilogramas e a altura em metros quando solicitado. A classificação de IMC é apenas um exercício de programação; não deve ser utilizada como avaliação de saúde. O separador decimal segue a configuração regional do Java: por exemplo, altura `1,75` em português do Brasil ou `1.75` em inglês dos EUA. Com 70 kg, o resultado exibido é 22,86 ou 22.86, respectivamente.

Para abrir a agenda de contatos:

```bash
javac -encoding UTF-8 AgendaContatos.java
java AgendaContatos
```

Use `1` para adicionar nome e telefone, `2` para listar, `3` para buscar por parte do nome e `0` para sair. Por exemplo, pesquisar `JOAO` encontra `João Silva`. Se mais de um contato corresponder à busca, a agenda mostra todos. Os dados ficam apenas na memória e são descartados ao fechar.

## Testes

Execute os 11 casos de fronteira sem dependências externas:

```bash
javac -encoding UTF-8 CalculadoraIMC.java TesteIMC.java
java TesteIMC
```

Para verificar também entradas válidas e inválidas:

```bash
javac -encoding UTF-8 CalculadoraIMC.java TesteEntradaIMC.java
java TesteEntradaIMC
```

Para testar cadastro, listagem e busca parcial da agenda:

```bash
javac -encoding UTF-8 AgendaContatos.java TesteAgendaContatos.java
java TesteAgendaContatos
```

## Próximos passos

- [x] Validar entradas numéricas e valores positivos.
- [x] Revisar as faixas de classificação do IMC.
- [x] Desenvolver a primeira versão da agenda de contatos.
- [ ] Adicionar testes e novos exemplos.

## Licença

Distribuído sob a [licença MIT](LICENSE).

## Projetos relacionados

Explore também [Aprendendo-Java](https://github.com/paulocdsrju/Aprendendo-Java), com uma coleção mais ampla de exercícios.

---

<div align="center">

Desenvolvido por [Paulo César](https://github.com/paulocdsrju) · Portfólio de estudos e projetos

</div>

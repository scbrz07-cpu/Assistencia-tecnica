🛠️ Sistema de Ordem de Serviço (POO em Java)

Sistema desenvolvido em Java para simular o gerenciamento de atendimentos e ordens de serviço de uma oficina mecânica ou assistência técnica. O projeto aplica na prática os pilares da Programação Orientada a Objetos (POO) para resolver regras de negócio reais.

🚀 Funcionalidades

• Cadastro de Serviço Padrão: Registra o atendimento aplicando automaticamente 10% de desconto fidelidade sobre o valor base.
• Cadastro de Serviço Urgente: Registra atendimentos prioritários adicionando uma taxa fixa de emergência (R$ 50,00).
• Listagem de Ordens: Exibe o resumo formatado de todos os serviços cadastrados (cliente, descrição do problema, número de controle, valor base e valor final).
• Cálculo de Faturamento: Soma automaticamente o valor total a receber de todas as ordens registradas no sistema.

🧠 Conceitos Aplicados

• Abstração e Encapsulamento: Classe base OrdemServico com atributos privados (private), getters, setters e validação contra valores negativos.
• Herança: Especialização das classes servicoPadrao e servicoUrgente herdando atributos e comportamentos da classe mãe (extends).
• Polimorfismo: Sobrescrita (@Override) do método calcularValorFinal() para aplicar regras de cobrança distintas conforme o tipo de atendimento.
• Coleções Dinâmicas: Uso de ArrayList<OrdemServico> para armazenar e percorrer objetos de diferentes subclasses na mesma lista.

💻 Tecnologias Utilizadas

• Java (JDK)
• Eclipse IDE
Desenvolvido por José Schmitt Braz

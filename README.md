# VetCare — Projeto Integrador I, Etapa 6
Abra esta pasta no NetBeans como projeto Java Ant (JDK 17 ou superior). Execute `ant run` ou Run Project para executar os testes em memória. Não exige MySQL para os testes.

Os serviços recebem interfaces de repositório por construtor. Para integração JDBC, instancie os DAOs correspondentes, disponibilize MySQL Connector/J no classpath e configure db.url, db.user e db.password como propriedades JVM. O SQL é destinado a uma base de desenvolvimento vazia. Não execute sobre dados reais. As credenciais do SQL são apenas exemplos didáticos; autenticação segura e autorização por perfil ainda precisam ser implementadas antes de produção.

A interface Swing original está no ZIP separado. O novo projeto contém o núcleo reutilizável, não uma aplicação web pronta. Os testes não verificam a integração real com MySQL.

# Lista 7

Abra o pom.xml como projeto Maven no IntelliJ. Execute Lista07 para iniciar o servidor.

1. Autenticação é confirmar quem está acessando. Por exemplo, a pessoa entra com usuário e senha. Autorização é decidir o que essa pessoa pode fazer. Por exemplo, só o administrador pode abrir o painel.
2. Em Seguranca.java, a rota pública permite acesso livre. As demais pedem autenticação.
3. Seguranca.java cria o codificador BCrypt. SenhaTest.java verifica a senha certa e a errada.
4. Em Rotas.java, o método painel exige o papel ADMIN.
5. Em um JWT assinado, o cabeçalho identifica o algoritmo, o payload contém os dados e a assinatura permite verificar a integridade e a origem com a chave apropriada. Quem recebe o token pode ler o payload. Por isso, senhas e outros segredos devem ficar fora dele.
6. Em Rotas.java, o GET de produtos documenta as respostas 200 e 404.
7. Após executar mvn package, use docker build -t lista07 . na pasta do projeto. O Dockerfile inicia o JAR gerado.
8. Defina MYSQL_ROOT_PASSWORD no ambiente e execute docker compose up -d para criar o MySQL com a base escola.
9. Em Catalogo.java, buscarProduto usa o código como chave do cache.
10. Na raiz do repositório, o arquivo .github/workflows/testes.yml chama ./mvnw verify a cada push ou pull request.

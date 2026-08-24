# Projeto Etapa 7

Projeto Java Maven baseado na Etapa 6, agora com testes unitários JUnit 5.

## Executar os testes no NetBeans

1. Abra este projeto no Apache NetBeans.
2. Clique com o botão direito no projeto.
3. Selecione **Test**.

Também é possível executar pelo terminal com:

```bash
mvn test
```

## Testes incluídos

- `ProdutoValidatorTest`
- `ProdutoServiceTest`
- `LoginServiceTest`

Os testes cobrem validação de produto, cadastro de produto e autenticação de usuário sem depender de banco de dados.

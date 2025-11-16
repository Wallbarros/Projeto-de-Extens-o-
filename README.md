
# Distribuidora Água e Gás do Bairro - Protótipo Android

**Personalizado para:** Distribuidora Água e Gás do Bairro  
**Endereço (fictício):** Rua Cabedelo, 182 - Redenção, Manaus - AM  
**Produtos iniciais:** Gás 5Kg, Gás 45Kg, Água 10L  
**Tema:** Azul e branco  
**Nome do app:** Distribuidora Água e Gás do Bairro

## Conteúdo do pacote
Este repositório contém um protótipo simples Android (Kotlin) com:
- Cadastro de pedidos
- Controle de estoque (Firebase Realtime Database)
- Marcação de pedido como entregue (decrementa estoque via transaction)
- Layouts básicos e README com instruções

> Observação: é necessário criar um projeto no Firebase e baixar `google-services.json` para colocar em `app/` antes de executar.

## Como abrir
1. Abra o Android Studio.
2. Escolha **Open an existing project** e selecione a pasta `distribuidora_app_wallace`.
3. Adicione seu `google-services.json` em `app/`.
4. Sincronize o Gradle e execute no emulador ou dispositivo.

## Estrutura do projeto (arquivos principais)
- `app/src/main/java/com/wallace/distribuidora/` - código Kotlin (MainActivity, NewOrderActivity, OrdersAdapter, model Order)
- `app/src/main/res/layout/` - layouts XML
- `app/build.gradle` e `build.gradle` - configurações Gradle (minimal)

## Observações de segurança (teste)
As regras do Firebase no protótipo estão com leitura/escrita liberadas para facilitar testes. **Não** use em produção. Ajuste regras e autenticação.


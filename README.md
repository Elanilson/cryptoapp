# Secure Storage Android (AES/GCM + Android Keystore)

Este projeto demonstra uma implementação simples, explícita e segura
para armazenamento de dados sensíveis no Android, utilizando Android
Keystore para gerenciamento de chaves e criptografia AES/GCM para
proteger as informações persistidas localmente.

## 🔐 Visão Geral

O fluxo de funcionamento é o seguinte:

1.  Uma chave AES é criada e armazenada no Android Keystore
2.  Os dados são criptografados usando AES/GCM/NoPadding
3.  Um IV aleatório é gerado automaticamente
4.  IV e dados criptografados são combinados em um único payload
5.  O payload é codificado em Base64 e salvo no SharedPreferences
6.  Para leitura, o processo é revertido usando o mesmo IV

A chave criptográfica nunca sai do Keystore.

## 📦 Estrutura do Código

### CryptoManager

Responsável pela geração/recuperação da chave, criptografia e
descriptografia.

Principais características: - Usa Android Keystore como provider - Gera
a chave automaticamente se não existir - Utiliza AES/GCM, garantindo
confidencialidade e integridade - IV sempre aleatório

### SecureStorage

Camada de persistência segura sobre SharedPreferences.

Funções: - Salvar valores criptografados - Ler valores
descriptografados - Remover dados armazenados

Formato do payload salvo: \[ivSize\]\[iv\]\[cipherText\]

## ⚠️ Observações Importantes

-   Não substitui EncryptedSharedPreferences
-   Não possui versionamento de payload
-   Não implementa rotação de chave
-   Foco em clareza e estudo do fluxo de criptografia

## ✅ Indicado para

-   Estudo de segurança no Android
-   Projetos próprios
-   Entendimento prático do Android Keystore
-   Casos onde transparência é prioridade

## 📄 Licença

Uso livre para estudo e adaptação em projetos pessoais.

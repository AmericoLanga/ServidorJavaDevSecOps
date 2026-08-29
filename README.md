# Servidor Java Backend Seguro - Pilepine DevSecOps

Projeto prático de automação de infraestrutura segura (IaC) e esteira de deploy para uma aplicação Java backend utilizando Ansible e Docker.

## 🛠 Tecnologias Utilizadas
* **Linguagem:** Java (Sockets com TLS/SSL)
* **Automação & IaC:** Ansible
* **Conteinerização:** Docker
* **Segurança & Scans:** Trivy, UFW, Fail2ban, Secret Scanning (Grep)

## 🛡 Camadas de Segurança Implementadas
1. **Hardening de Rede:** Configuração automatizada do firewall UFW bloqueando portas desnecessárias e liberando apenas 22 (SSH) e 8082 (App TLS).
2. **Proteção Brute-Force:** Ativação e gerenciamento do serviço Fail2ban.
3. **Análise de Vulnerabilidades (SCA):** Escaneamento da imagem Docker com Trivy antes de autorizar o deploy.
4. **Secret Scanning:** Sanitização estática na esteira para barrar credenciais ou tokens expostos.
5. **Least Privilege:** Conteinerização configurada para execução com usuário não-root.

## 🚀 Como Executar
```bash
ansible-playbook deploy-servidor.yml
```

## 📸 Evidências de Execução

### 1. Execução do Ansible (Pipeline Limpa)
<img width="1366" height="728" alt="qq" src="https://github.com/user-attachments/assets/89301fc5-bcc7-461f-87ec-d1b8361d7807" />


### 2. Container Docker Ativo (Porta 8082)
<img width="1366" height="728" alt="PrintDevSecOps" src="https://github.com/user-attachments/assets/c3043e6c-26a0-4414-a264-5706be675a43" />

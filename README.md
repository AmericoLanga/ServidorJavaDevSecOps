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

## 📸 Evidências de Execução

### 1. Execução do Ansible (Pipeline Limpa)
![Resultado do Ansible - PLAY RECAP]
<img width="1366" height="728" alt="qq" src="https://github.com/user-attachments/assets/919b38ce-d7e6-4d2c-9a68-78338e9512cd" />


### 2. Container Docker Ativo (Porta 8082)
![Container Docker em Execução]
<img width="1366" height="728" alt="PrintDevSecOps" src="https://github.com/user-attachments/assets/d3d85429-7306-4dc9-89fe-105b6dd3a42f" />

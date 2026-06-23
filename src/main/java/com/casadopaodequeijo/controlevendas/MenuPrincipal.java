/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author caio.cdsilva
 */
package com.casadopaodequeijo.controlevendas;

@org.springframework.stereotype.Component
public class MenuPrincipal extends javax.swing.JFrame {

    @org.springframework.beans.factory.annotation.Autowired
private ProdutoRepository produtoRepository;

@org.springframework.beans.factory.annotation.Autowired
private VendaRepository vendaRepository;

// 🌟 ESSA LINHA DEVE FICAR AQUI (ESTAVA FALTANDO!)
private java.util.List<Produto> listaProdutosVenda = new java.util.ArrayList<>();
    public MenuPrincipal() {
        initComponents();
    }

    @jakarta.annotation.PostConstruct
    public void posInicializacao() {
        carregarEstoque();
    }

    // 🌟 CERTIFIQUE-SE DE QUE ESTE MÉTODO ESTÁ AQUI NO TOPO TAMBÉM:
    // 🌟 LINHA 31: O método começa aqui
    private void carregarEstoque() {
        javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tblEstoque.getModel();
        modelo.setNumRows(0);
        modelo.setColumnIdentifiers(new Object[]{"ID", "Nome do Produto", "Preço (R$)", "Qtd Vendida"});

        listaProdutosVenda = produtoRepository.findAll();
        
        // 🌟 LINHA NOVA 1: Limpa o Combo Box antes de rodar o laco, para não duplicar os itens!
        cbProdutos.removeAllItems();

        for (Produto p : listaProdutosVenda) {
            modelo.addRow(new Object[]{
                p.getId(),
                p.getNome(),
                p.getPreco(),
                p.getQuantidadeVendida()
            });
            
            // 🌟 LINHA NOVA 2: Coloca o nome do produto dentro da caixinha de seleção!
            cbProdutos.addItem(p.getNome());
        } // 1. Aqui fecha o laço 'for' (Linha 54)
        
        atualizarDashboard(); // 2. A chamada fica dentro do método!
        atualizarInsights();  // 🌟 COLOQUE ESTA LINHA EXATAMENTE AQUI!
    } // 🌟 ADICIONE ESTA CHAVE AQUI PARA FECHAR O MÉTODO carregarEstoque()

    private void carregarHistorico() {
        javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tblHistorico.getModel();
        modelo.setNumRows(0);
        modelo.setColumnIdentifiers(new Object[]{"ID Venda", "Produto", "Qtd", "Total Pago", "Data/Hora"});

        // Busca todas as vendas salvas no banco
        java.util.List<Venda> listaVendas = vendaRepository.findAll();
        
        // Formatador para deixar a data bonita (Ex: 22/06/2026 15:30)
        java.time.format.DateTimeFormatter formatador = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        for (Venda v : listaVendas) {
            modelo.addRow(new Object[]{
                v.getId(),
                v.getProdutoNome(),
                v.getQuantidade(),
                String.format("R$ %.2f", v.getValorTotal()),
                v.getDataHora().format(formatador)
            });
        }
    }
    private void atualizarDashboard() {
        double totalFaturado = 0.0;
        int totalItensVendidos = 0;
        
        // Variáveis para descobrir o campeão de vendas
        String produtoCampeao = "Nenhum produto";
        int maiorQuantidade = 0;

        // 1. Varre a lista fazendo todas as contas de uma vez só!
        for (Produto p : listaProdutosVenda) {
            // Conta o faturamento
            totalFaturado += p.getPreco() * p.getQuantidadeVendida();
            
            // Soma o total de itens que saíram
            totalItensVendidos += p.getQuantidadeVendida();
            
            // Regra para descobrir o mais vendido:
            if (p.getQuantidadeVendida() > maiorQuantidade) {
                maiorQuantidade = p.getQuantidadeVendida();
                produtoCampeao = p.getNome();
            }
        }

        // 2. Atualiza todas as labels da tela de uma vez só!
        lblTotalFaturado.setText(String.format("Total Faturado: R$ %.2f", totalFaturado));
        lblTotalItensVendidos.setText("Total de Itens Vendidos: " + totalItensVendidos + " unidades");
        lblProdutoCampeao.setText("Produto Campeão: " + produtoCampeao + " (" + maiorQuantidade + " saídas)");
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblEstoque = new javax.swing.JTable();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblHistorico = new javax.swing.JTable();
        jPanel6 = new javax.swing.JPanel();
        lblEstoqueCritico = new javax.swing.JLabel();
        lblTicketMedio = new javax.swing.JLabel();
        lblHorarioPico = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        lblTotalFaturado = new javax.swing.JLabel();
        lblTotalItensVendidos = new javax.swing.JLabel();
        lblProdutoCampeao = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        txtPreco = new javax.swing.JTextField();
        btnSalvar = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        cbProdutos = new javax.swing.JComboBox<>();
        txtQuantidadeVenda = new javax.swing.JTextField();
        btnConfirmarVenda = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        tblEstoque.setBackground(new java.awt.Color(144, 238, 144));
        tblEstoque.setForeground(new java.awt.Color(153, 153, 255));
        tblEstoque.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tblEstoque.setSelectionBackground(new java.awt.Color(255, 255, 255));
        tblEstoque.setSelectionForeground(new java.awt.Color(153, 153, 153));
        jScrollPane1.setViewportView(tblEstoque);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 504, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 349, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("Estoque", jPanel4);

        jPanel5.setBackground(new java.awt.Color(144, 238, 144));

        tblHistorico.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tblHistorico);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 504, Short.MAX_VALUE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 349, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Histórico", jPanel5);

        jPanel6.setBackground(new java.awt.Color(144, 238, 144));

        lblEstoqueCritico.setText("jLabel5");

        lblTicketMedio.setText("jLabel6");

        lblHorarioPico.setText("jLabel7");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblHorarioPico)
                    .addComponent(lblTicketMedio)
                    .addComponent(lblEstoqueCritico))
                .addContainerGap(416, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addComponent(lblEstoqueCritico)
                .addGap(40, 40, 40)
                .addComponent(lblTicketMedio)
                .addGap(47, 47, 47)
                .addComponent(lblHorarioPico)
                .addContainerGap(164, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Insights", jPanel6);

        jPanel1.setBackground(new java.awt.Color(144, 238, 144));

        lblTotalFaturado.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        lblTotalFaturado.setText("jLabel5");

        lblTotalItensVendidos.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        lblTotalItensVendidos.setText("jLabel5");

        lblProdutoCampeao.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        lblProdutoCampeao.setText("jLabel5");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblProdutoCampeao)
                    .addComponent(lblTotalItensVendidos)
                    .addComponent(lblTotalFaturado))
                .addContainerGap(418, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addComponent(lblTotalFaturado)
                .addGap(31, 31, 31)
                .addComponent(lblTotalItensVendidos)
                .addGap(47, 47, 47)
                .addComponent(lblProdutoCampeao)
                .addContainerGap(168, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Dashboard", jPanel1);

        jPanel3.setBackground(new java.awt.Color(144, 238, 144));

        jLabel1.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jLabel1.setText("Nome do Produto:");

        jLabel2.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jLabel2.setText("Preço (R$):");

        btnSalvar.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        btnSalvar.setText("Salvar Produto");
        btnSalvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalvarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtPreco, javax.swing.GroupLayout.DEFAULT_SIZE, 111, Short.MAX_VALUE)
                    .addComponent(txtNome))
                .addGap(18, 18, 18)
                .addComponent(btnSalvar)
                .addContainerGap(85, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtPreco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSalvar))
                .addContainerGap(237, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Cadastrar Produto", jPanel3);

        jPanel2.setBackground(new java.awt.Color(144, 238, 144));

        cbProdutos.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Café", "Pão de Queijo", "Brownie" }));

        txtQuantidadeVenda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtQuantidadeVendaActionPerformed(evt);
            }
        });

        btnConfirmarVenda.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        btnConfirmarVenda.setText("Confirmar Venda");
        btnConfirmarVenda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmarVendaActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jLabel3.setText("Selecione o Produto:");

        jLabel4.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jLabel4.setText("Quantidade:");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnConfirmarVenda))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(117, 117, 117)
                                .addComponent(txtQuantidadeVenda, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(65, 65, 65)
                        .addComponent(cbProdutos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(177, 177, 177))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(56, 56, 56)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cbProdutos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(54, 54, 54)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtQuantidadeVenda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 117, Short.MAX_VALUE)
                .addComponent(btnConfirmarVenda)
                .addGap(53, 53, 53))
        );

        jTabbedPane1.addTab("Registrar Venda", jPanel2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1, javax.swing.GroupLayout.Alignment.TRAILING)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane1)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarActionPerformed
         // 1. Pegar o texto digitado nas caixas
        String nome = txtNome.getText().trim();
        String precoTexto = txtPreco.getText().trim();

        // 2. Validação simples para não salvar em branco
        if (nome.isEmpty() || precoTexto.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Por favor, preencha todos os campos!");
            return;
        }

        try {
            // 3. Converter o texto do preço para um número decimal (double)
            double preco = Double.parseDouble(precoTexto.replace(",", "."));

            // 4. Criar o objeto Produto com os dados inseridos
            Produto novoProduto = new Produto(nome, preco);

            // 5. Salvar diretamente no banco de dados
            produtoRepository.save(novoProduto);

            // 6. Avisar o usuário que deu certo
            javax.swing.JOptionPane.showMessageDialog(this, "Produto '" + nome + "' cadastrado com sucesso!");

            // 🌟 ATUALIZA A TELA NA HORA!
            carregarEstoque();

            // 7. Limpar os campos para o próximo cadastro
            txtNome.setText("");
            txtPreco.setText("");
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Por favor, digite um preço válido!");
        }                                        
    }//GEN-LAST:event_btnSalvarActionPerformed

    private void btnConfirmarVendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarVendaActionPerformed

       // Verifica se há algum produto selecionado
        int indexSelecionado = cbProdutos.getSelectedIndex();
        if (indexSelecionado == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Por favor, selecione um produto!");
            return;
        }
        
        try {
            // quantidade digitada pelo usuário
            int qtdVendida = Integer.parseInt(txtQuantidadeVenda.getText());
            
            if (qtdVendida <= 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "A quantidade deve ser maior que zero!");
                return;
            }
            
            // Pega o produto correspondente na nossa lista
            Produto produtoSelecionado = listaProdutosVenda.get(indexSelecionado);
            
            // Soma a nova quantidade à quantidade que ele já tinha vendido antes
            int novaQtdTotal = produtoSelecionado.getQuantidadeVendida() + qtdVendida;
            produtoSelecionado.setQuantidadeVendida(novaQtdTotal);
            
            // Salva a atualização no banco de dados
            produtoRepository.save(produtoSelecionado);
            // 🌟 PASSO NOVO: Criar o registro do Histórico de Vendas!
        int qtdVendidaAgora = Integer.parseInt(txtQuantidadeVenda.getText());
        double valorTotalDaVenda = produtoSelecionado.getPreco() * qtdVendidaAgora;

        // Cria o objeto Venda com o produto, quantidade, valor total e a data/hora exata de AGORA
        Venda novaVenda = new Venda(
            produtoSelecionado.getNome(),
            qtdVendidaAgora,
            valorTotalDaVenda,
            java.time.LocalDateTime.now()
        );

        // Salva na tabela de vendas do banco
        vendaRepository.save(novaVenda);

        // Força a tabela da aba Histórico a se atualizar na hora!
        carregarHistorico();
            
            // 6Avisa que deu certo, limpa o campo e atualizamos as tabelas/combos
            javax.swing.JOptionPane.showMessageDialog(this, "Venda registrada com sucesso!");
            txtQuantidadeVenda.setText("");
            carregarEstoque();
            
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Por favor, digite um número válido na quantidade!");
        }
    }
        private void atualizarInsights() {  
        java.util.List<Venda> todasVendas = vendaRepository.findAll();
        java.util.List<Produto> todosProdutos = produtoRepository.findAll();

        // 1. MÁGICA DO TICKET MÉDIO (Faturamento / Quantidade de Vendas)
        double faturamentoTotal = 0.0;
        for (Venda v : todasVendas) {
            faturamentoTotal += v.getValorTotal();
        }
        double ticketMedio = todasVendas.isEmpty() ? 0.0 : faturamentoTotal / todasVendas.size();
        lblTicketMedio.setText(String.format("Ticket Médio por Cliente: R$ %.2f", ticketMedio));

        // 2. MÁGICA DO ESTOQUE CRÍTICO (Avisa se algum produto tiver menos de 5 unidades)
        StringBuilder criticos = new StringBuilder("🚨 Estoque Crítico (< 5 un): ");
        boolean temCritico = false;
        for (Produto p : todosProdutos) {
            // 🌟 LINHA CORRIGIDA ABAIXO (Sem o ponto extra e com o 'Q' maiúsculo):
            if (p.getQuantidade() < 5) { 
                criticos.append(p.getNome()).append(" ( Restam: ").append(p.getQuantidade()).append(" ) | ");
                temCritico = true;
            }
        }
        if (!temCritico) {
            lblEstoqueCritico.setText("✅ Estoque Seguro: Todos os produtos estão bem abastecidos!");
        } else {
            lblEstoqueCritico.setText(criticos.toString());
        }

        // 3. MÁGICA DO HORÁRIO DE PICO (Descobre a hora em que mais vende)
        int[] contagemHoras = new int[24];
        for (Venda v : todasVendas) {
            int horaDaVenda = v.getDataHora().getHour();
            contagemHoras[horaDaVenda]++;
        }
        
        int horaCampea = -1;
        int maiorQuantidadeVendas = 0;
        for (int h = 0; h < 24; h++) {
            if (contagemHoras[h] > maiorQuantidadeVendas) {
                maiorQuantidadeVendas = contagemHoras[h];
                horaCampea = h;
            }
        }
        
        if (horaCampea != -1 && maiorQuantidadeVendas > 0) {
            lblHorarioPico.setText(String.format("⏰ Horário de Pico: Entre %02dh00 e %02dh00 (%d vendas registradas)", 
                    horaCampea, horaCampea + 1, maiorQuantidadeVendas));
        } else {
            lblHorarioPico.setText("⏰ Horário de Pico: Aguardando mais vendas para calcular.");
        }
    }//GEN-LAST:event_btnConfirmarVendaActionPerformed

    private void txtQuantidadeVendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtQuantidadeVendaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtQuantidadeVendaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnConfirmarVenda;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JComboBox<String> cbProdutos;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel lblEstoqueCritico;
    private javax.swing.JLabel lblHorarioPico;
    private javax.swing.JLabel lblProdutoCampeao;
    private javax.swing.JLabel lblTicketMedio;
    private javax.swing.JLabel lblTotalFaturado;
    private javax.swing.JLabel lblTotalItensVendidos;
    private javax.swing.JTable tblEstoque;
    private javax.swing.JTable tblHistorico;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtPreco;
    private javax.swing.JTextField txtQuantidadeVenda;
    // End of variables declaration//GEN-END:variables
}

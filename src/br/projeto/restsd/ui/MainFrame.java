package br.projeto.restsd.ui;

import br.projeto.restsd.client.ApiException;
import br.projeto.restsd.client.GeoDbClient;
import br.projeto.restsd.client.GeoDbConfig;
import br.projeto.restsd.model.CityDetails;
import br.projeto.restsd.model.CitySummary;
import br.projeto.restsd.model.Country;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {
    private final JTextField cityPrefixField = new JTextField("San", 16);
    private final JTextField countryPrefixField = new JTextField("Bra", 10);
    private final JTextArea detailsArea = new JTextArea(10, 50);
    private final JLabel statusLabel = new JLabel("Pronto. Configure config.properties com sua chave RapidAPI.");

    private final DefaultTableModel cityModel = new DefaultTableModel(
            new Object[]{"ID", "Cidade", "Região", "País", "População", "Lat", "Lon"}, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private final DefaultTableModel countryModel = new DefaultTableModel(
            new Object[]{"Código", "Nome", "WikiDataId", "Moedas"}, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    };

    private final JTable cityTable = new JTable(cityModel);
    private final JTable countryTable = new JTable(countryModel);
    private GeoDbClient client;

    public MainFrame() {
        super("ProjetoRestSD - Cliente GeoDB Cities (REST)");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
        add(buildTop(), BorderLayout.NORTH);
        add(buildCenter(), BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(null);
        initClient();
    }

    private JComponent buildTop() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton citiesBtn = new JButton("Buscar Cidades (GET)");
        JButton detailsBtn = new JButton("Detalhes Cidade (GET)");
        JButton countriesBtn = new JButton("Buscar Países (GET)");
        citiesBtn.addActionListener(e -> searchCities());
        detailsBtn.addActionListener(e -> loadSelectedCityDetails());
        countriesBtn.addActionListener(e -> searchCountries());
        p.add(new JLabel("Prefixo cidade:")); p.add(cityPrefixField); p.add(citiesBtn); p.add(detailsBtn);
        p.add(Box.createHorizontalStrut(12));
        p.add(new JLabel("Prefixo país:")); p.add(countryPrefixField); p.add(countriesBtn);
        return p;
    }

    private JComponent buildCenter() {
        detailsArea.setEditable(false);
        detailsArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        cityTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JSplitPane topSplit = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                new JScrollPane(cityTable), new JScrollPane(countryTable));
        topSplit.setResizeWeight(0.6);
        JSplitPane mainSplit = new JSplitPane(JSplitPane.VERTICAL_SPLIT, topSplit, new JScrollPane(detailsArea));
        mainSplit.setResizeWeight(0.65);
        mainSplit.setPreferredSize(new Dimension(980, 560));
        return mainSplit;
    }

    private void initClient() {
        try {
            client = new GeoDbClient(GeoDbConfig.load());
            statusLabel.setText("Cliente configurado. Pronto para chamadas GET à GeoDB Cities.");
        } catch (Exception e) {
            client = null;
            statusLabel.setText("Configuração pendente: " + e.getMessage());
        }
    }

    private void searchCities() {
        runAsync("Buscando cidades...", () -> {
            ensureClient();
            String prefix = cityPrefixField.getText().trim();
            List<CitySummary> cities = client.findCities(prefix, 10, 0);
            SwingUtilities.invokeLater(() -> {
                cityModel.setRowCount(0);
                for (CitySummary c : cities) {
                    cityModel.addRow(new Object[]{c.getId(), c.getName(), c.getRegion(), c.getCountryCode(),
                            c.getPopulation(), c.getLatitude(), c.getLongitude()});
                }
                statusLabel.setText("GET /geo/cities retornou " + cities.size() + " resultado(s).");
            });
        });
    }

    private void loadSelectedCityDetails() {
        int row = cityTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Selecione uma cidade na tabela."); return; }
        int cityId = Integer.parseInt(String.valueOf(cityModel.getValueAt(row, 0)));
        runAsync("Buscando detalhes da cidade...", () -> {
            ensureClient();
            CityDetails d = client.getCityDetails(cityId);
            SwingUtilities.invokeLater(() -> {
                detailsArea.setText(formatDetails(d));
                statusLabel.setText("GET /geo/cities/" + cityId + " concluído.");
            });
        });
    }

    private void searchCountries() {
        runAsync("Buscando países...", () -> {
            ensureClient();
            String prefix = countryPrefixField.getText().trim();
            List<Country> countries = client.findCountries(prefix, 10, 0);
            SwingUtilities.invokeLater(() -> {
                countryModel.setRowCount(0);
                for (Country c : countries) {
                    countryModel.addRow(new Object[]{c.getCode(), c.getName(), c.getWikiDataId(),
                            String.join(", ", c.getCurrencyCodes())});
                }
                statusLabel.setText("GET /geo/countries retornou " + countries.size() + " resultado(s).");
            });
        });
    }

    private void ensureClient() throws Exception {
        if (client == null) initClient();
        if (client == null) throw new IllegalStateException("Cliente não configurado. Verifique config.properties.");
    }

    private void runAsync(String status, ThrowingRunnable action) {
        statusLabel.setText(status);
        new SwingWorker<Void, Void>() {
            private Exception error;
            protected Void doInBackground() { try { action.run(); } catch (Exception e) { error = e; } return null; }
            protected void done() {
                if (error != null) showError(error);
            }
        }.execute();
    }

    private void showError(Exception e) {
        String msg = e.getMessage();
        if (e instanceof ApiException) {
            ApiException api = (ApiException) e;
            msg = api.getMessage() + "\nHTTP " + api.getStatusCode();
        }
        statusLabel.setText("Erro: " + e.getMessage());
        JOptionPane.showMessageDialog(this, msg, "Erro na chamada REST", JOptionPane.ERROR_MESSAGE);
    }

    private String formatDetails(CityDetails d) {
        return "ID: " + d.getId()
                + "\nNome: " + d.getName()
                + "\nPaís: " + d.getCountry() + " (" + d.getCountryCode() + ")"
                + "\nRegião: " + d.getRegion() + " (" + d.getRegionCode() + ")"
                + "\nLatitude: " + d.getLatitude()
                + "\nLongitude: " + d.getLongitude()
                + "\nPopulação: " + d.getPopulation()
                + "\nElevação (m): " + (d.getElevationMeters() == null ? "N/A" : d.getElevationMeters())
                + "\nTimezone: " + d.getTimezone();
    }

    @FunctionalInterface private interface ThrowingRunnable { void run() throws Exception; }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}

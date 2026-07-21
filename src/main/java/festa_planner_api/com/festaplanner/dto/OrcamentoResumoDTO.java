package festa_planner_api.com.festaplanner.dto;

import java.time.LocalDate;

public class OrcamentoResumoDTO {

    private Long id;
    private String tipoFesta;
    private LocalDate dataFesta;
    private LocalDate dataSolicitacao;
    private String status;
    private Double valorEstimado;

    public OrcamentoResumoDTO() {}

    public OrcamentoResumoDTO(Long id, String tipoFesta, LocalDate dataFesta, LocalDate dataSolicitacao,
                               String status, Double valorEstimado) {
        this.id = id;
        this.tipoFesta = tipoFesta;
        this.dataFesta = dataFesta;
        this.dataSolicitacao = dataSolicitacao;
        this.status = status;
        this.valorEstimado = valorEstimado;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTipoFesta() { return tipoFesta; }
    public void setTipoFesta(String tipoFesta) { this.tipoFesta = tipoFesta; }

    public LocalDate getDataFesta() { return dataFesta; }
    public void setDataFesta(LocalDate dataFesta) { this.dataFesta = dataFesta; }

    public LocalDate getDataSolicitacao() { return dataSolicitacao; }
    public void setDataSolicitacao(LocalDate dataSolicitacao) { this.dataSolicitacao = dataSolicitacao; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Double getValorEstimado() { return valorEstimado; }
    public void setValorEstimado(Double valorEstimado) { this.valorEstimado = valorEstimado; }
}
package br.com.escola.coleta;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "pontos_de_coleta")
@Getter @Setter @NoArgsConstructor
public class PontoDeColeta {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String nome;
    @Column(nullable = false)
    private String endereco;
    @Column(nullable = false)
    private String bairro;
    @Enumerated(EnumType.STRING) @Column(name = "material_aceito", nullable = false)
    private MaterialAceito materialAceito;

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getEndereco() { return endereco; }
    public String getBairro() { return bairro; }
    public MaterialAceito getMaterialAceito() { return materialAceito; }
    public void setNome(String nome) { this.nome = nome; }
    public void setEndereco(String endereco) { this.endereco = endereco; }
    public void setBairro(String bairro) { this.bairro = bairro; }
    public void setMaterialAceito(MaterialAceito materialAceito) { this.materialAceito = materialAceito; }
}

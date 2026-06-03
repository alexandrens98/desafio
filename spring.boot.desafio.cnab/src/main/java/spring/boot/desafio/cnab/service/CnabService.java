package spring.boot.desafio.cnab.service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import spring.boot.desafio.cnab.model.TipoTransacao;
import spring.boot.desafio.cnab.model.Transacao;
import spring.boot.desafio.cnab.repository.TransacaoRepository;

@Service
public class CnabService {
    
    private final TransacaoRepository transacaoRepository;

    public CnabService(TransacaoRepository transacaoRepository) {
        this.transacaoRepository = transacaoRepository;
    }

    public void arquivoProcessar(MultipartFile file) {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                Transacao transacao = parseLinhaCnab(linha);
                transacaoRepository.save(transacao);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Transacao parseLinhaCnab(String linha) {
        Transacao transacao = new Transacao();

        int tipoCodigo = Integer.parseInt(linha.substring(0, 1));
        transacao.setTipo(TipoTransacao.fromCodigo(tipoCodigo));

        String dataStr = linha.substring(1, 9); // AAAAMMDD
        String horaStr = linha.substring(42, 48); // HHMMSS
        LocalDateTime dataHora = LocalDateTime.parse(
            dataStr + horaStr,
            DateTimeFormatter.ofPattern("yyyyMMddHHmmss")
        );
        transacao.setData(dataHora);

        BigDecimal valor = new BigDecimal(linha.substring(9, 19))
                .divide(BigDecimal.valueOf(100));
        transacao.setValor(valor);

        transacao.setCpf(linha.substring(19, 30));
        transacao.setCartao(linha.substring(30, 42));
        transacao.setDonoLoja(linha.substring(48, 62).trim());
        transacao.setNomeLoja(linha.substring(62, 81).trim());

        return transacao;
    }
}

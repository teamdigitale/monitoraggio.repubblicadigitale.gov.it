package it.pa.repdgt.surveymgmt.restapi;

import it.pa.repdgt.shared.exception.CodiceErroreEnum;
import it.pa.repdgt.surveymgmt.exception.RegistroAttivitaException;
import it.pa.repdgt.shared.entity.RegistroAttivitaEntity;
import it.pa.repdgt.shared.restapi.param.SceltaProfiloParam;
import it.pa.repdgt.surveymgmt.model.FileUpdated;
import it.pa.repdgt.surveymgmt.model.URIPresigned;
import it.pa.repdgt.surveymgmt.service.RegistroAttivitaService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.persistence.Entity;
import javax.persistence.EntityNotFoundException;
import javax.validation.Valid;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/registroAttivita")
public class RegistroAttivitaRestApi {

    private final RegistroAttivitaService registroAttivitaService;

    @PostMapping()
    public RegistroAttivitaEntity saveRegistroAttivita(
            @RequestBody @Valid RegistroAttivitaEntity registroAttivitaEntity) {
        try {
            return registroAttivitaService.saveRegistroAttivita(registroAttivitaEntity);
        } catch (IllegalArgumentException e) {
            throw new RegistroAttivitaException(CodiceErroreEnum.RA03, e);
        }
    }

    @GetMapping("/polling/{jobUUID}")
    public RegistroAttivitaEntity getRegistroAttivitaByUUID(@PathVariable String jobUUID) {
        return registroAttivitaService.getRegistroAttivitaByUUID(jobUUID);
    }

    @PostMapping(path = "/search")
    public Page<RegistroAttivitaEntity> getRegistroAttivita(
            @RequestParam(name = "page", defaultValue = "0") Integer page,
            @RequestParam(name = "size", defaultValue = "10") Integer size,
            @RequestBody @Valid SceltaProfiloParam sceltaProfiloParam) {
        try {
            return registroAttivitaService.getRegistroAttivita(page, size, sceltaProfiloParam);
        } catch (IllegalArgumentException e) {
            throw new RegistroAttivitaException(CodiceErroreEnum.RA04, e);
        }
    }

    @PutMapping(value = "{registroAttivitaId}/generateDownloadPu")
    public URIPresigned generateAttachmentDownloadPU(
            @PathVariable Long registroAttivitaId) {
        return URIPresigned.builder()
                .uri(registroAttivitaService.generateDownloadPresignedUrl(registroAttivitaId))
                .build();
    }

    @PutMapping(value = "{registroAttivitaId}/generateUploadPu")
    public URIPresigned generateAttachmentUploadPU(
            @PathVariable Long registroAttivitaId,
            @RequestParam String fileName) {
        return URIPresigned.builder()
                .uri(registroAttivitaService.generateUploadPresignedUrl(registroAttivitaId, fileName))
                .build();
    }

    @PatchMapping("{registroAttivitaId}")
    public ResponseEntity<Void> updateRegistroAttivita(@PathVariable Long registroAttivitaId,
            @RequestBody FileUpdated file) {
        registroAttivitaService.update(registroAttivitaId, file.getIsFileUpdated());
        return ResponseEntity.ok().build();
    }
}

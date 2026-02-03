package com.italo.aws_emulator.api

import com.italo.aws_emulator.model.FileMetric
import com.italo.aws_emulator.model.FileRequest
import com.italo.aws_emulator.service.FileService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/files")
class FileStorageController(
    private val fileService: FileService
) {

    @PostMapping
    fun receiveFile(
        @RequestBody dto: FileRequest
    ): ResponseEntity<String> {
        fileService.saveFile(dto.filename, dto.content)
        return ResponseEntity.ok("Conteudo Salvo!")
    }

    @GetMapping("/files/{filename}")
    fun readFile(
        @PathVariable filename: String
    ): ResponseEntity<String> {
        val content = fileService.readFile(filename)
        return if(content.isEmpty()){
            ResponseEntity.notFound().build()
        }else {
            ResponseEntity.ok(content)
        }
    }

    @GetMapping("/metrics/{filename}")
    fun getMetrics(
        @PathVariable filename: String
    ): ResponseEntity<FileMetric> {
        val metric = fileService.getMetrics(filename)
        return if(metric == null){
            ResponseEntity.notFound().build()
        }else {
            ResponseEntity.ok(metric)
        }
    }
}

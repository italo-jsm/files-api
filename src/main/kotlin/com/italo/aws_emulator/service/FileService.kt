package com.italo.aws_emulator.service

import com.italo.aws_emulator.model.FileMetric
import org.springframework.stereotype.Service
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths

@Service
class FileService {

    private val basePath: Path = Paths.get("storage")
    private val metrics = mutableMapOf<String, FileMetric>()

    fun saveFile(filename: String, content: String): String {

        if (Files.notExists(basePath)) {
            Files.createDirectories(basePath)
        }

        val metric = metrics.getOrPut(filename) { FileMetric(0, 0, 0) }
        metric.uploads += 1

        val filePath = basePath.resolve(filename)

        Files.writeString(filePath, content)
        return "OK"
    }

    fun readFile(filename: String): String {
        val filePath = resolvePath(filename)
        val metric = metrics.getOrPut(filename) { FileMetric(0, 0, 0) }
        metric.errors += 1
        if (Files.notExists(filePath)) {
            return ""
        }
        metric.reads += 1
        return Files.readString(filePath)
    }

    fun getMetrics(filename: String): FileMetric? {
        val metric = metrics[filename]
        return metric
    }

    private fun resolvePath(filename: String): Path {
        val path = basePath.resolve(filename).normalize()

        if (!path.startsWith(basePath)) {
            throw IllegalArgumentException("Invalid filename")
        }

        return path
    }
}
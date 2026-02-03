package com.italo.aws_emulator

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class AwsEmulatorApplication

fun main(args: Array<String>) {
	runApplication<AwsEmulatorApplication>(*args)
}

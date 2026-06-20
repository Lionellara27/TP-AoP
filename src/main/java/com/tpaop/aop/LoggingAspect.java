package com.tpaop.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.stream.Collectors;

@Aspect
public class LoggingAspect {

    // Fijate que acá le indicamos la ruta exacta a tu anotación Log
    @Before("execution(@com.tpaop.aop.Log * *(..))")
    public void registrarAntes(JoinPoint joinPoint) {

        String metodo = joinPoint.getSignature().getName();
        Object[] argumentos = joinPoint.getArgs();
        String parametros;

        if (argumentos == null || argumentos.length == 0) {
            parametros = "sin parametros";
        } else {
            parametros = Arrays.stream(argumentos)
                    .map(Object::toString)
                    .collect(Collectors.joining("|"));
        }

        String fechaHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss"));
        String linea = String.format("\"%s\", \"%s\", \"%s\"\n", metodo, parametros, fechaHora);

        try (FileWriter fw = new FileWriter("log_auditoria.txt", true);
             PrintWriter pw = new PrintWriter(fw)) {
            pw.print(linea);
        } catch (Exception e) {
            System.out.println("Error al escribir el log: " + e.getMessage());
        }
    }
}
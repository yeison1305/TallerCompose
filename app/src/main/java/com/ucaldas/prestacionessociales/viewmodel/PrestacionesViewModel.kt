package com.ucaldas.prestacionessociales.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.ucaldas.prestacionessociales.model.PrestacionesResult

class PrestacionesViewModel: ViewModel() {
    companion object {
        const val SalarioMinimo = 1300000.0
        const val AuxilioTransporte = 162000.0
        const val Dias = 360.0
    }
    var salario by mutableStateOf("")
    var diasTrabajados by mutableStateOf("")
    var siAuxilioTransporte by mutableStateOf(false)
    var resultado by mutableStateOf(PrestacionesResult())
    var Errormensaje by mutableStateOf<String?>(null)
    fun calcularPrestaciones() {
        Errormensaje = null
        val salarioD = salario.toDoubleOrNull()
        val diasD = diasTrabajados.toDoubleOrNull()


        if (salarioD == null || salarioD <= 0) {
            Errormensaje = "El monto del salario debe ser mayor a 0"
            return
        }
        if (diasD == null || diasD < 1 || diasD > Dias) {
            Errormensaje = "Los dias que se ingresan tienen que ser de 1 a 360"
            return
        }
        val aplicaAuxilio = salarioD <= (SalarioMinimo * 2)
        siAuxilioTransporte = aplicaAuxilio

        val prima: Double
        val cesantias: Double

        if (aplicaAuxilio) {
            prima = ((salarioD + AuxilioTransporte) * diasD) / 360
            cesantias = ((salarioD+ AuxilioTransporte) * diasD) / 360
        } else {
            prima = (salarioD * diasD) / 360
            cesantias = (salarioD * diasD) / 360
        }
        val interesesCesantias = (cesantias * diasD * 0.12) / 360
        val vacaciones = (salarioD * diasD) / 720.0
        val total = prima + cesantias + interesesCesantias + vacaciones
        resultado = PrestacionesResult(
            prima = prima,
            cesantias = cesantias,
            interesesCesantias = interesesCesantias,
            vacaciones = vacaciones,
            total = total
        )
    }

    fun limpiarCampos() {
        salario = ""
        diasTrabajados = ""
        siAuxilioTransporte = false
        resultado = PrestacionesResult()
        Errormensaje = null
    }
}


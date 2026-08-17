package com.amandiogon.calculadora

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.amandiogon.calculadora.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    // Estado da calculadora
    private var current = "0"          // valor em edição (string exibida no display principal)
    private var expression = ""       // expressão completa exibida em cima (ex.: "12 + 5")
    private var pendingOp: String? = null
    private var storedValue: Double? = null
    private var justEvaluated = false  // true se o último botão foi "="

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val digits = listOf(
            binding.btn0, binding.btn1, binding.btn2, binding.btn3, binding.btn4,
            binding.btn5, binding.btn6, binding.btn7, binding.btn8, binding.btn9
        )
        digits.forEachIndexed { idx, btn ->
            btn.setOnClickListener { onDigit(idx.toString()) }
        }

        binding.btnDot.setOnClickListener { onDot() }
        binding.btnClear.setOnClickListener { onClear() }
        binding.btnSign.setOnClickListener { onToggleSign() }
        binding.btnPercent.setOnClickListener { onPercent() }

        binding.btnAdd.setOnClickListener { onOperator("+") }
        binding.btnSub.setOnClickListener { onOperator("−") }
        binding.btnMul.setOnClickListener { onOperator("×") }
        binding.btnDiv.setOnClickListener { onOperator("÷") }
        binding.btnEquals.setOnClickListener { onEquals() }

        render()
    }

    private fun onDigit(d: String) {
        if (justEvaluated) {
            // Após "=", um dígito inicia uma nova conta.
            current = d
            expression = ""
            pendingOp = null
            storedValue = null
            justEvaluated = false
        } else if (current == "0") {
            current = if (d == "0") "0" else d
        } else {
            if (current.replace("-", "").replace(".", "").length >= 15) return
            current += d
        }
        render()
    }

    private fun onDot() {
        if (justEvaluated) {
            current = "0."
            expression = ""
            pendingOp = null
            storedValue = null
            justEvaluated = false
        } else if (!current.contains(".")) {
            current += "."
        }
        render()
    }

    private fun onClear() {
        current = "0"
        expression = ""
        pendingOp = null
        storedValue = null
        justEvaluated = false
        render()
    }

    private fun onToggleSign() {
        if (current == "0") return
        current = if (current.startsWith("-")) current.drop(1) else "-$current"
        render()
    }

    private fun onPercent() {
        val v = current.toDoubleOrNull() ?: return
        // Em contexto de operação, % aplica sobre o valor acumulado; isolado, divide por 100.
        val base = storedValue ?: v
        val result = if (storedValue != null) base * v / 100.0 else v / 100.0
        current = formatNumber(result)
        render()
    }

    private fun onOperator(op: String) {
        val value = current.toDoubleOrNull() ?: 0.0
        if (pendingOp != null && storedValue != null && !justEvaluated) {
            // Encadeia a operação pendente antes de aplicar a nova.
            val partial = applyOp(storedValue!!, pendingOp!!, value)
            storedValue = partial
            expression = formatNumber(partial) + " " + op
        } else {
            storedValue = value
            expression = formatNumber(value) + " " + op
        }
        pendingOp = op
        justEvaluated = false
        current = "0"
        render()
    }

    private fun onEquals() {
        if (pendingOp == null || storedValue == null) {
            justEvaluated = true
            render()
            return
        }
        val value = current.toDoubleOrNull() ?: storedValue!!
        val result = applyOp(storedValue!!, pendingOp!!, value)
        expression = formatNumber(storedValue!!) + " " + pendingOp + " " + formatNumber(value) + " ="
        current = formatNumber(result)
        storedValue = null
        pendingOp = null
        justEvaluated = true
        render()
    }

    private fun applyOp(a: Double, op: String, b: Double): Double = when (op) {
        "+" -> a + b
        "−" -> a - b
        "×" -> a * b
        "÷" -> if (b == 0.0) Double.NaN else a / b
        else -> b
    }

    private fun formatNumber(v: Double): String {
        if (v.isNaN()) return "Erro"
        if (v.isInfinite()) return "Erro"
        if (v == v.toLong().toDouble()) {
            val l = v.toLong()
            return l.toString()
        }
        // Limita casas decimais para evitar ruído de ponto flutuante.
        val rounded = String.format("%.8f", v).trimEnd('0').trimEnd('.')
        return rounded
    }

    private fun render() {
        binding.tvResult.text = current
        binding.tvExpression.text = expression
    }
}

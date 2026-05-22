package prjRedeNeuralKotlin

import java.io.*
import java.time.Duration
import java.time.Instant
import java.util.*

class clsRedeNeural {
    private var modEpocaDisplay = 1
    var tempoInicial: Instant? = null
    private var tempoIntermediario: Instant? = null
    var tempoFinal: Instant? = null
    private val TipoSaida = 0
    private val TipoErro = 0
    private val TipoDeltaS = 0
    private var i = 0
    private val j = 0
    private var k = 0
    private var p = 0
    private val np = 0
    private val op = 0
    private val epoca = 0
    private var numPadroes = 0
    private var numEntrada = 0
    var numEscondida: Int = 0
    private var numSaida = 0
    var numIteracoes: Int = 100
    private var minimoValorEntrada = 0
    private var maximoValorEntrada = 0
    private var minimoValorAlvo = 0
    private var maximoValorAlvo = 0

    // int ranpad[NUMEROPADROES+1];
    private var ranpad: IntArray? = null

    // double entrada[NUMEROPADROES+1][NUMEROENTRADAS+1];
    private var entrada: Array<DoubleArray?>? = null

    // double target[NUMEROPADROES+1][NUMEROSAIDAS+1];
    private var target: Array<DoubleArray?>? = null

    // double SomaEscondida[NUMEROPADROES+1][NUMEROESCONDIDA+1];
    private var SomaEscondida: Array<DoubleArray?>? = null

    // double W12[NUMEROENTRADAS+1][NUMEROESCONDIDA+1];
    private var W12: Array<DoubleArray?>? = null

    // double Escondida[NUMEROPADROES+1][NUMEROESCONDIDA+1];
    private var Escondida: Array<DoubleArray?>? = null

    // double SomaSaida[NUMEROPADROES+1][NUMEROSAIDAS+1];
    private var SomaSaida: Array<DoubleArray?>? = null

    // double W23[NUMEROESCONDIDA+1][NUMEROSAIDAS+1];
    private var W23: Array<DoubleArray?>? = null

    // double SAIDA[NUMEROPADROES+1][NUMEROSAIDAS+1];
    private var Saida: Array<DoubleArray?>? = null

    // double DeltaS[NUMEROSAIDAS+1];
    private var DeltaS: DoubleArray? = null

    // double somaDWS[NUMEROESCONDIDA+1];
    private var somaDWS: DoubleArray? = null

    // double DeltaE[NUMEROESCONDIDA+1];
    private var DeltaE: DoubleArray? = null

    // double DeltaW12[NUMEROENTRADAS+1][NUMEROESCONDIDA+1];
    private var DeltaW12: Array<DoubleArray?>? = null

    // double DeltaW23[NUMEROESCONDIDA+1][NUMEROSAIDAS+1];
    private var DeltaW23: Array<DoubleArray?>? = null

    private var Erro = 0.0
    private val eta = 0.05
    private val alpha = 0.0
    private val wmax = 1.0
    var erroLimite: Double = 0.0001
    var primeiraExecucao: Int = 1

    private val objRandom = Random()

    protected fun finalize() {
    }

    private fun rando(): Double {
        return objRandom.nextDouble()
    }

    object sttGerarArquivoMatriz {
        var coluna: Int = 0
        var linha: Int = 0
        var comprimento: Int = 0
        var minimoValor: Int = 0
        var maximoValor: Int = 0
    }

    fun mtdCriarVetorDinamicoInteger(Comprimento: Int): IntArray {
        val Vetor = IntArray(Comprimento)

        return Vetor
    }

    fun mtdCriarMatrizDinamicaInteger(Linha: Int, Coluna: Int): Array<IntArray?> {
        val Matriz = arrayOfNulls<IntArray>(Linha)

        for (i in 0..<Linha) {
            Matriz[i] = IntArray(Coluna)
        }

        return Matriz
    }

    fun mtdCriarVetorDinamicoDouble(Comprimento: Int): DoubleArray {
        val Vetor = DoubleArray(Comprimento)

        return Vetor
    }

    fun mtdCriarMatrizDinamicaDouble(Linha: Int, Coluna: Int): Array<DoubleArray?> {
        val Matriz = arrayOfNulls<DoubleArray>(Linha)

        for (i in 0..<Linha) {
            Matriz[i] = DoubleArray(Coluna)
        }

        return Matriz
    }

    fun mtdObterVetorDinamicoInteger(Vetor: IntArray, Comprimento: Int) {
        for (i in 0..<Comprimento) {
            println("Vetor[" + i + "]: " + Vetor[i])
        }
    }

    fun mtdObterMatrizDinamicaInteger(Matriz: Array<IntArray?>, Linha: Int, Coluna: Int) {
        for (i in 0..<Linha) {
            for (j in 0..<Coluna) {
                println("Matriz[" + i + "][" + j + "]: " + Matriz[i]!![j])
            }
        }
    }

    fun mtdObterVetorDinamicoDouble(Vetor: DoubleArray, Comprimento: Int) {
        for (i in 0..<Comprimento) {
            println("Vetor[" + i + "]: " + Vetor[i])
        }
    }

    fun mtdObterMatrizDinamicaDouble(Matriz: Array<DoubleArray?>, Linha: Int, Coluna: Int) {
        for (i in 0..<Linha) {
            for (j in 0..<Coluna) {
                println("Matriz[" + i + "][" + j + "]: " + Matriz[i]!![j])
            }
        }
    }

    fun mtdPreencherVetorDinamicoInteger(Comprimento: Int, Conteudo: Int): IntArray {
        val Vetor = IntArray(Comprimento)

        for (i in 0..<Comprimento) {
            Vetor[i] = Conteudo
        }

        return Vetor
    }

    fun mtdPreencherMatrizDinamicaInteger(Linha: Int, Coluna: Int, Conteudo: Int): Array<IntArray?> {
        val Matriz = arrayOfNulls<IntArray>(Linha)

        for (i in 0..<Linha) {
            for (j in 0..<Coluna) {
                Matriz[i]!![j] = Conteudo
            }
        }

        return Matriz
    }

    fun mtdPreencherVetorDinamicoDouble(Comprimento: Int, Conteudo: Double): DoubleArray {
        val Vetor = DoubleArray(Comprimento)

        for (i in 0..<Comprimento) {
            Vetor[i] = Conteudo
        }

        return Vetor
    }

    fun mtdPreencherMatrizDinamicaDouble(Linha: Int, Coluna: Int, Conteudo: Double): Array<DoubleArray?> {
        val Matriz = arrayOfNulls<DoubleArray>(Linha)

        for (i in 0..<Linha) {
            Matriz[i] = DoubleArray(Coluna)

            for (j in 0..<Coluna) {
                Matriz[i]!![j] = Conteudo
            }
        }

        return Matriz
    }

    @Throws(IOException::class)
    fun mtdGerarArquivoMatriz(
        Arquivo: String,
        coluna: Int,
        linha: Int,
        comprimento: Int,
        minimoValor: Int,
        maximoValor: Int
    ): Array<DoubleArray?>? {
        var coluna = coluna
        var linha = linha
        var comprimento = comprimento
        var minimoValor = minimoValor
        var maximoValor = maximoValor
        var numero = StringBuilder()
        var i = 0
        var j = 0
        var enterRepetido = 1
        var espacoRepetido = 1
        var pontoRepetido = 0
        var sinalRepetido = 0
        var ultimaEntrada = 0
        var maxcoluna = 0
        var contador = 0
        var numeroEspaco = 0
        var chr = 0
        val vetnum = DoubleArray(100000)
        val Matriz: Array<DoubleArray?>?

        val fr = FileReader(Arquivo)
        val br = BufferedReader(fr)

        coluna = 0
        linha = 0

        while (chr > -1) {
            if ((((chr == '-'.code) or (chr == '+'.code) or (chr == '.'.code) or (chr == ','.code)) and ((pontoRepetido == 0) or (sinalRepetido == 0))) or ((chr >= '0'.code) and (chr <= '9'.code))) {
                if (chr == ','.code) {
                    chr = '.'.code
                }
                numero.append(chr.toChar())
                if (((numero.toString() !== "-") and (numero.toString() !== "+")) and ((numero.toString() !== ".") and (numero.toString() !== ","))) {
                    vetnum[numeroEspaco] = numero.toString().toDouble()
                }
                enterRepetido = 0
                espacoRepetido = 0
                if ((chr == '-'.code) or (chr == '+'.code)) {
                    sinalRepetido++
                }
                if ((chr == '.'.code) or (chr == ','.code)) {
                    pontoRepetido++
                }
                ultimaEntrada = 1
            } else {
                if (!((chr == '-'.code) or (chr == '+'.code) or (chr == '.'.code) or (chr == ','.code))) {
                    contador = 0

                    if (espacoRepetido == 0) {
                        coluna++
                        numeroEspaco++
                        numero = StringBuilder()
                    }
                    espacoRepetido++

                    if ((chr == 10) or (chr == 13)) {
                        if (enterRepetido == 0) {
                            if (maxcoluna < (coluna)) {
                                maxcoluna = (coluna)
                            }
                            coluna = 0
                            linha++
                            numero = StringBuilder()
                        }
                        enterRepetido++
                    }

                    pontoRepetido = 0
                    sinalRepetido = 0
                } else {
                    enterRepetido = 0
                    espacoRepetido = 0
                    pontoRepetido++
                    sinalRepetido++
                }
                ultimaEntrada = 0
            }

            chr = br.read()
        }

        numeroEspaco++
        linha++
        coluna = maxcoluna
        comprimento = numeroEspaco

        if (ultimaEntrada == 0) {
            linha--
        }

        minimoValor = vetnum[0].toInt()
        maximoValor = vetnum[0].toInt()

        i = 0
        while (i < (comprimento)) {
            if ((minimoValor) >= vetnum[i].toInt()) {
                minimoValor = vetnum[i].toInt()
            }
            if ((maximoValor) <= vetnum[i].toInt()) {
                maximoValor = vetnum[i].toInt()
            }
            i++
        }


        // mtdCriarMatrizDinamicaDouble(Matriz, (*linha + 1), (*coluna + 1));
        Matriz = arrayOfNulls<DoubleArray>((linha + 1))

        i = 0
        while (i < (linha + 1)) {
            Matriz[i] = DoubleArray((coluna + 1))
            i++
        }

        // mtdPreencherMatrizDinamicaDouble(Matriz, (*linha + 1), (*coluna + 1), ((vetnum[(int)(((i - 1) * (*coluna)) + (j - 1))]) - (*minimoValor)) / ((*maximoValor) - (*minimoValor)));
        i = 1
        while (i < (linha + 1)) {
            j = 1
            while (j < (coluna + 1)) {
                Matriz[i]!![j] =
                    ((vetnum[(((i - 1) * (coluna)) + (j - 1))]) - (minimoValor)) / ((maximoValor) - (minimoValor))
                j++
            }
            i++
        }

        sttGerarArquivoMatriz.coluna = coluna
        sttGerarArquivoMatriz.linha = linha
        sttGerarArquivoMatriz.comprimento = comprimento
        sttGerarArquivoMatriz.minimoValor = minimoValor
        sttGerarArquivoMatriz.maximoValor = maximoValor

        br.close()

        return Matriz
    }

    fun mtdGerarVetorMatriz() {
        // int ranpad[NUMEROPADROES+1];
        ranpad = mtdCriarVetorDinamicoInteger(numPadroes + 1)

        // double SomaEscondida[NUMEROPADROES+1][NUMEROESCONDIDA+1];
        SomaEscondida = mtdCriarMatrizDinamicaDouble(numPadroes + 1, numEscondida + 1)

        // double W12[NUMEROENTRADAS+1][NUMEROESCONDIDA+1];
        W12 = mtdCriarMatrizDinamicaDouble(numEntrada + 1, numEscondida + 1)


        // double Escondida[NUMEROPADROES+1][NUMEROESCONDIDA+1];
        Escondida = mtdCriarMatrizDinamicaDouble(numPadroes + 1, numEscondida + 1)

        // double SomaSaida[NUMEROPADROES+1][NUMEROSAIDAS+1];
        SomaSaida = mtdCriarMatrizDinamicaDouble(numPadroes + 1, numSaida + 1)

        // double W23[NUMEROESCONDIDA+1][NUMEROSAIDAS+1];
        W23 = mtdCriarMatrizDinamicaDouble(numEscondida + 1, numSaida + 1)

        // double Saida[NUMEROPADROES+1][NUMEROSAIDAS+1];
        Saida = mtdCriarMatrizDinamicaDouble(numPadroes + 1, numSaida + 1)

        // double DeltaS[NUMEROSAIDAS+1];
        DeltaS = mtdCriarVetorDinamicoDouble(numSaida + 1)

        // double somaDWS[NUMEROESCONDIDA+1];
        somaDWS = mtdCriarVetorDinamicoDouble(numEscondida + 1)

        // double DeltaE[NUMEROESCONDIDA+1];
        DeltaE = mtdCriarVetorDinamicoDouble(numEscondida + 1)

        // double DeltaW12[NUMEROENTRADAS+1][NUMEROESCONDIDA+1];
        DeltaW12 = mtdCriarMatrizDinamicaDouble(numEntrada + 1, numEscondida + 1)

        // double DeltaW23[NUMEROESCONDIDA+1][NUMEROSAIDAS+1];
        DeltaW23 = mtdCriarMatrizDinamicaDouble(numEscondida + 1, numSaida + 1)
    }

    fun mtdFinalizarVetorMatriz() {
        // int ranpad[NUMEROPADROES+1];
        ranpad = null

        // double entrada[NUMEROPADROES+1][NUMEROENTRADAS+1];
        entrada = null

        // double target[NUMEROPADROES+1][NUMEROSAIDAS+1];
        target = null

        // double SomaEscondida[NUMEROPADROES+1][NUMEROESCONDIDA+1];
        SomaEscondida = null

        // double W12[NUMEROENTRADAS+1][NUMEROESCONDIDA+1];
        W12 = null

        // double Escondida[NUMEROPADROES+1][NUMEROESCONDIDA+1];
        Escondida = null

        // double SomaSaida[NUMEROPADROES+1][NUMEROSAIDAS+1];
        SomaSaida = null

        // double W23[NUMEROESCONDIDA+1][NUMEROSAIDAS+1];
        W23 = null

        // double SAIDA[NUMEROPADROES+1][NUMEROSAIDAS+1];
        Saida = null

        // double DeltaS[NUMEROSAIDAS+1];
        DeltaS = null

        // double somaDWS[NUMEROESCONDIDA+1];
        somaDWS = null

        // double DeltaE[NUMEROESCONDIDA+1];
        DeltaE = null

        // double DeltaW12[NUMEROENTRADAS+1][NUMEROESCONDIDA+1];
        DeltaW12 = null

        // double DeltaW23[NUMEROESCONDIDA+1][NUMEROSAIDAS+1];
        DeltaW23 = null
    }

    @Throws(IOException::class)
    fun mtdObterEntradasTreinamento() {
        val coluna = 0
        val linha = 0
        val comprimento = 0
        // double entrada[NUMEROPADROES+1][NUMEROENTRADAS+1];
        entrada = mtdGerarArquivoMatriz(
            "entradastreinamento.dat",
            coluna,
            linha,
            comprimento,
            minimoValorEntrada,
            maximoValorEntrada
        )
        numEntrada = sttGerarArquivoMatriz.coluna
        numPadroes = sttGerarArquivoMatriz.linha
        minimoValorEntrada = sttGerarArquivoMatriz.minimoValor
        maximoValorEntrada = sttGerarArquivoMatriz.maximoValor
    }

    @Throws(IOException::class)
    fun mtdObterEntradasExecucao() {
        val coluna = 0
        val linha = 0
        val comprimento = 0
        // double entrada[NUMEROPADROES+1][NUMEROENTRADAS+1];
        entrada = mtdGerarArquivoMatriz(
            "entradasteste.dat",
            coluna,
            linha,
            comprimento,
            minimoValorEntrada,
            maximoValorEntrada
        )
        numEntrada = sttGerarArquivoMatriz.coluna
        numPadroes = sttGerarArquivoMatriz.linha
        minimoValorEntrada = sttGerarArquivoMatriz.minimoValor
        maximoValorEntrada = sttGerarArquivoMatriz.maximoValor
    }

    @Throws(IOException::class)
    fun mtdObterAlvosTreinamento() {
        val coluna = 0
        val linha = 0
        val comprimento = 0
        // double target[NUMEROPADROES+1][NUMEROSAIDAS+1];
        target = mtdGerarArquivoMatriz("target.dat", coluna, linha, comprimento, minimoValorAlvo, maximoValorAlvo)
        numSaida = sttGerarArquivoMatriz.coluna
        numPadroes = sttGerarArquivoMatriz.linha
        minimoValorAlvo = sttGerarArquivoMatriz.minimoValor
        maximoValorAlvo = sttGerarArquivoMatriz.maximoValor

        mtdEscreverNumeroColunasAlvos()
    }

    @Throws(IOException::class)
    fun mtdZerarAlvosExecucao(linha: Int) {
        mtdObterNumeroColunasAlvos()

        val coluna = numSaida

        // double target[NUMEROPADROES+1][NUMEROSAIDAS+1];
        target = mtdCriarMatrizDinamicaDouble(linha + 1, coluna + 1)

        target = mtdPreencherMatrizDinamicaDouble(linha + 1, coluna + 1, 0.0)
    }

    @Throws(IOException::class)
    fun mtdExportarPesos() {
        var m: Int
        var n: Int
        // cfPtr = fopen("pesos.dat", "w");
        val fw = FileWriter("pesos.dat", false)
        val bw = BufferedWriter(fw)

        n = 0
        while (n < (numEscondida + 1)) {
            m = 0
            while (m < (numEntrada + 1)) {
                bw.append(W12!![m]!![n].toString() + (if (m < numEntrada) "\t" else ""))
                m++
            }

            bw.append("\n")
            n++
        }

        n = 0
        while (n < (numSaida + 1)) {
            m = 0
            while (m < (numEscondida + 1)) {
                bw.append(W23!![m]!![n].toString() + (if (m < numEscondida) "\t" else ""))
                m++
            }

            if (n < numSaida) {
                bw.append("\n")
            }
            n++
        }

        bw.close()
    }

    @Throws(IOException::class)
    fun mtdIniciarPesos() {
        var m: Int
        var n: Int

        val Retorno = ""

        var strLinha = ""
        var vetLinha: Array<String?>?

        val fr = FileReader("pesos.dat")
        val br = BufferedReader(fr)

        n = 0
        while (n < (numEscondida + 1)) {
            strLinha = br.readLine()
            vetLinha = strLinha.split("\t".toRegex()).dropLastWhile { it.isEmpty() }.toTypedArray()

            m = 0
            while (m < (numEntrada + 1)) {
                W12!![m]!![n] = vetLinha[m]!!.toDouble()
                m++
            }
            n++
        }

        n = 0
        while (n < (numSaida + 1)) {
            strLinha = br.readLine()
            vetLinha = strLinha.split("\t".toRegex()).dropLastWhile { it.isEmpty() }.toTypedArray()

            m = 0
            while (m < (numEscondida + 1)) {
                W23!![m]!![n] = vetLinha[m]!!.toDouble()
                m++
            }
            n++
        }

        br.close()
    }

    fun mtdDefinirModEpocaDisplay() {
        if (numIteracoes >= 100) {
            modEpocaDisplay = (numIteracoes / 100)
        } else {
            modEpocaDisplay = 1
        }
    }

    @Throws(IOException::class)
    fun mtdObterNumeroArquivo(EnderecoArquivo: String): String {
        var Retorno = ""

        val fr = FileReader(EnderecoArquivo)
        val br = BufferedReader(fr)

        var intCharUnicode = br.read()
        var chrCharUnicode = intCharUnicode.toChar()
        val strNumero = StringBuilder()

        while (intCharUnicode > -1) {
            if ("-+0123456789.,ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".contains(chrCharUnicode.toString())) {
                strNumero.append(chrCharUnicode)
                Retorno = strNumero.toString()
            }

            intCharUnicode = br.read()
            chrCharUnicode = intCharUnicode.toChar()
        }

        br.close()

        return Retorno
    }

    @Throws(IOException::class)
    fun mtdObterErroTreinamento() {
        Erro = mtdObterNumeroArquivo("errotreinamento.dat").toDouble()
    }

    @Throws(IOException::class)
    fun mtdEscreverErroTreinamento() {
        val fw = FileWriter("errotreinamento.dat", false)
        val bw = BufferedWriter(fw)

        bw.append(Erro.toString())
        bw.close()
    }

    @Throws(IOException::class)
    fun mtdObterNumeroNeuronios() {
        numEscondida = mtdObterNumeroArquivo("numeroneuronios.dat").toInt()
    }

    @Throws(IOException::class)
    fun mtdEscreverNumeroNeuronios() {
        val fw = FileWriter("numeroneuronios.dat", false)
        val bw = BufferedWriter(fw)

        bw.append(numEscondida.toString())
        bw.close()
    }

    @Throws(IOException::class)
    fun mtdObterNumeroColunasAlvos() {
        if (numSaida <= 0) {
            mtdObterAlvosTreinamento()

            mtdEscreverNumeroColunasAlvos()
        } else {
            numSaida = mtdObterNumeroArquivo("numerocolunasalvos.dat").toInt()
        }
    }

    @Throws(IOException::class)
    fun mtdEscreverNumeroColunasAlvos() {
        val fw = FileWriter("numerocolunasalvos.dat", false)
        val bw = BufferedWriter(fw)

        bw.append(numSaida.toString())
        bw.close()
    }

    @Throws(IOException::class)
    fun mtdEscreverSaida(TipoResultado: Int) {
        var strEnderecoArquivo = ""

        if (TipoResultado == 0) {
            strEnderecoArquivo = "resultadostreinamento.dat"
        } else if (TipoResultado == 1) {
            strEnderecoArquivo = "resultadosteste.dat"
        }

        val fw = FileWriter(strEnderecoArquivo, false)
        val bw = BufferedWriter(fw)

        tempoIntermediario = Instant.now()
        // fprintf(cfPtr, "NETWORK DATA - Epoca %d - Neuronios %d - Iteracoes %d - Erro %lf - Tempo Execucao %.0lf [s].\n\nPat:\t", epoca, numEscondida, numIteracoes, Erro, difftime(tempoIntermediario, tempoInicial)); // Mostra as SAIDAs
        bw.append(
            "NETWORK DATA - Epoca " + epoca + " - Neuronios " + numEscondida + " - Erro " + Erro + " - Tempo Execucao " + Duration.between(
                tempoInicial,
                tempoIntermediario
            ).toSeconds() + " [s].\n\nPat:\t"
        )

        i = 1
        while (i < (numEntrada + 1)) {
            bw.append("Entrada " + i + "\t")
            i++
        }

        k = 1
        while (k < (numSaida + 1)) {
            bw.append("Alvo " + k + "\tSaida " + k + "\t")
            k++
        }

        p = 1
        while (p < (numPadroes + 1)) {
            bw.append("\n" + p + "\t")

            i = 1
            while (i < (numEntrada + 1)) {
                bw.append((entrada!![p]!![i] * (maximoValorEntrada - minimoValorEntrada) + (minimoValorEntrada)).toString() + "\t")
                i++
            }

            k = 1
            while (k < (numSaida + 1)) {
                bw.append((target!![p]!![k] * (maximoValorEntrada - minimoValorEntrada) + (minimoValorEntrada)).toString() + "\t" + (Saida!![p]!![k] * (maximoValorAlvo - minimoValorAlvo) + (minimoValorAlvo)) + "\t")
                k++
            }
            p++
        }

        tempoIntermediario = Instant.now()
        // fprintf(stdout, "NETWORK DATA - Epoca %d - Neuronios %d - Iteracoes %d - Erro %lf - Tempo Execucao %.0lf [s].\n\nPat:\t", epoca, numEscondida, numIteracoes, Erro, difftime(tempoIntermediario, tempoInicial)); // Mostra as SAIDAs
        print(
            "NETWORK DATA - Epoca " + epoca + " - Neuronios " + numEscondida + " - Erro " + Erro + " - Tempo Execucao " + Duration.between(
                tempoInicial,
                tempoIntermediario
            ).toSeconds() + " [s].\n\nPat:\t"
        )

        i = 1
        while (i < (numEntrada + 1)) {
            print("Entrada " + i + "\t")
            i++
        }

        k = 1
        while (k < (numSaida + 1)) {
            print("Alvo " + k + "\tSaida " + k + "\t")
            k++
        }

        p = 1
        while (p < (numPadroes + 1)) {
            print("\n" + p + "\t")
            i = 1
            while (i < (numEntrada + 1)) {
                print((entrada!![p]!![i] * (maximoValorEntrada - minimoValorEntrada) + (minimoValorEntrada)).toString() + "\t")
                i++
            }
            k = 1
            while (k < (numSaida + 1)) {
                print((target!![p]!![k] * (maximoValorEntrada - minimoValorEntrada) + (minimoValorEntrada)).toString() + "\t" + (Saida!![p]!![k] * (maximoValorAlvo - minimoValorAlvo) + (minimoValorAlvo)) + "\t")
                k++
            }
            p++
        }

        print("\n\n")

        bw.close()


        // mtdPausar();
    }

    @Throws(IOException::class)
    fun mtdTreinarRedeNeural(): Int {
        var retorno = 0

        java.io.FileWriter("erro_TreinamentoRedeNeural.dat", false).use { fw ->
            java.io.BufferedWriter(fw).use { bw ->

                mtdDefinirModEpocaDisplay()
                mtdObterEntradasTreinamento()
                mtdObterAlvosTreinamento()
                mtdGerarVetorMatriz()

                for (j in 1..numEscondida) {
                    // Inicializa W12 e DeltaW12
                    for (i in 0..numEntrada) {
                        DeltaW12!![i]!![j] = 0.0
                        W12!![i]!![j] = 2.0 * (rando() - 0.5) * wmax
                    }
                }

                for (k in 1..numSaida) {
                    // Inicializa W23 e DeltaW23
                    for (j in 0..numEscondida) {
                        DeltaW23!![j]!![k] = 0.0
                        W23!![j]!![k] = 2.0 * (rando() - 0.5) * wmax
                    }
                }

                var epoca = 1
                while (numIteracoes <= 0 || epoca <= numIteracoes) {
                    // Randomiza ordem dos padrões
                    for (p in 1..numPadroes) {
                        ranpad!![p] = p
                    }
                    for (p in 1..numPadroes) {
                        val np = (p + rando() * (numPadroes - p)).toInt()
                        val op = ranpad!![p]
                        ranpad!![p] = ranpad!![np]
                        ranpad!![np] = op
                    }

                    var Erro = 0.0

                    for (np in 1..numPadroes) {
                        val p = ranpad!![np]

                        // Camada escondida
                        for (j in 1..numEscondida) {
                            SomaEscondida!![p]!![j] = W12!![0]!![j]
                            for (i in 1..numEntrada) {
                                SomaEscondida!![p]!![j] += entrada!![p]!![i] * W12!![i]!![j]
                            }
                            Escondida!![p]!![j] = 1.0 / (1.0 + Math.exp(-SomaEscondida!![p]!![j]))
                        }

                        // Camada de saída
                        for (k in 1..numSaida) {
                            SomaSaida!![p]!![k] = W23!![0]!![k]
                            for (j in 1..numEscondida) {
                                SomaSaida!![p]!![k] += Escondida!![p]!![j] * W23!![j]!![k]
                            }

                            Saida!![p]!![k] = when (TipoSaida) {
                                0 -> 1.0 / (1.0 + Math.exp(-SomaSaida!![p]!![k]))
                                1 -> SomaSaida!![p]!![k]
                                else -> SomaSaida!![p]!![k]
                            }

                            Erro += when (TipoErro) {
                                0 -> 0.5 * (target!![p]!![k] - Saida!![p]!![k]) * (target!![p]!![k] - Saida!![p]!![k])
                                1 -> -(target!![p]!![k] * Math.log(Saida!![p]!![k]) +
                                        (1.0 - target!![p]!![k]) * Math.log(1.0 - Saida!![p]!![k]))
                                else -> 0.0
                            }

                            DeltaS!![k] = when (TipoDeltaS) {
                                0 -> (target!![p]!![k] - Saida!![p]!![k]) * Saida!![p]!![k] * (1.0 - Saida!![p]!![k])
                                1, 2 -> target!![p]!![k] - Saida!![p]!![k]
                                else -> 0.0
                            }
                        }

                        // Retropropagação para camada escondida
                        for (j in 1..numEscondida) {
                            var somaDWS = 0.0
                            for (k in 1..numSaida) {
                                somaDWS += W23!![j]!![k] * DeltaS!![k]
                            }
                            DeltaE!![j] = somaDWS * Escondida!![p]!![j] * (1.0 - Escondida!![p]!![j])
                        }

                        // Atualiza pesos W12
                        for (j in 1..numEscondida) {
                            DeltaW12!![0]!![j] = eta * DeltaE!![j] + alpha * DeltaW12!![0]!![j]
                            W12!![0]!![j] += DeltaW12!![0]!![j]
                            for (i in 1..numEntrada) {
                                DeltaW12!![i]!![j] = eta * entrada!![p]!![i] * DeltaE!![j] + alpha * DeltaW12!![i]!![j]
                                W12!![i]!![j] += DeltaW12!![i]!![j]
                            }
                        }

                        // Atualiza pesos W23
                        for (k in 1..numSaida) {
                            DeltaW23!![0]!![k] = eta * DeltaS!![k] + alpha * DeltaW23!![0]!![k]
                            W23!![0]!![k] += DeltaW23!![0]!![k]
                            for (j in 1..numEscondida) {
                                DeltaW23!![j]!![k] = eta * Escondida!![p]!![j] * DeltaS!![k] + alpha * DeltaW23!![j]!![k]
                                W23!![j]!![k] += DeltaW23!![j]!![k]
                            }
                        }
                    }

                    if (epoca % modEpocaDisplay == 0 || epoca == numIteracoes) {
                        val tempoIntermediario = java.time.Instant.now()
                        val tempoSec = java.time.Duration.between(tempoInicial, tempoIntermediario).seconds
                        val linha = "NETWORK DATA - Epoca $epoca - Neuronios $numEscondida - Iteracoes $numIteracoes - Erro $Erro - Tempo Execucao $tempoSec [s].\n"
                        bw.append(linha)
                        println(linha)
                    }

                    if (Erro < erroLimite) break
                    epoca++
                }
            }
        }

        mtdExportarPesos()
        mtdEscreverErroTreinamento()
        mtdEscreverSaida(0)
        mtdFinalizarVetorMatriz()
        retorno = 1
        return retorno
    }

    @Throws(IOException::class)
    fun mtdExecutarRedeNeural(): Int {
        var retorno = 0

        java.io.FileWriter("erro_ExecucaoRedeNeural.dat", false).use { fw ->
            java.io.BufferedWriter(fw).use { bw ->

                mtdDefinirModEpocaDisplay()
                mtdObterEntradasExecucao()
                mtdZerarAlvosExecucao(numPadroes)
                mtdGerarVetorMatriz()
                mtdIniciarPesos()

                var epoca = 1
                while (numIteracoes <= 0 || epoca <= numIteracoes) {
                    // Randomiza ordem dos padrões
                    for (p in 1..numPadroes) {
                        ranpad!![p] = p
                    }
                    for (p in 1..numPadroes) {
                        val np = (p + rando() * (numPadroes - p)).toInt()
                        val op = ranpad!![p]
                        ranpad!![p] = ranpad!![np]
                        ranpad!![np] = op
                    }

                    var Erro = 0.0

                    for (np in 1..numPadroes) {
                        val p = ranpad!![np]

                        // Camada escondida
                        for (j in 1..numEscondida) {
                            SomaEscondida!![p]!![j] = W12!![0]!![j]
                            for (i in 1..numEntrada) {
                                SomaEscondida!![p]!![j] += entrada!![p]!![i] * W12!![i]!![j]
                            }
                            Escondida!![p]!![j] = 1.0 / (1.0 + Math.exp(-SomaEscondida!![p]!![j]))
                        }

                        // Camada de saída
                        for (k in 1..numSaida) {
                            SomaSaida!![p]!![k] = W23!![0]!![k]
                            for (j in 1..numEscondida) {
                                SomaSaida!![p]!![k] += Escondida!![p]!![j] * W23!![j]!![k]
                            }

                            Saida!![p]!![k] = when (TipoSaida) {
                                0 -> 1.0 / (1.0 + Math.exp(-SomaSaida!![p]!![k]))
                                1 -> SomaSaida!![p]!![k]
                                else -> SomaSaida!![p]!![k]
                            }

                            Erro += when (TipoErro) {
                                0 -> 0.5 * (target!![p]!![k] - Saida!![p]!![k]) * (target!![p]!![k] - Saida!![p]!![k])
                                1 -> -(target!![p]!![k] * Math.log(Saida!![p]!![k]) +
                                        (1.0 - target!![p]!![k]) * Math.log(1.0 - Saida!![p]!![k]))
                                else -> 0.0
                            }

                            DeltaS!![k] = when (TipoDeltaS) {
                                0 -> (target!![p]!![k] - Saida!![p]!![k]) * Saida!![p]!![k] * (1.0 - Saida!![p]!![k])
                                1, 2 -> target!![p]!![k] - Saida!![p]!![k]
                                else -> 0.0
                            }
                        }

                        // Retropropagação para camada escondida
                        for (j in 1..numEscondida) {
                            var somaDWS = 0.0
                            for (k in 1..numSaida) {
                                somaDWS += W23!![j]!![k] * DeltaS!![k]
                            }
                            DeltaE!![j] = somaDWS * Escondida!![p]!![j] * (1.0 - Escondida!![p]!![j])
                        }

                        // Atualiza pesos W12
                        for (j in 1..numEscondida) {
                            DeltaW12!![0]!![j] = eta * DeltaE!![j] + alpha * DeltaW12!![0]!![j]
                            W12!![0]!![j] += DeltaW12!![0]!![j]
                            for (i in 1..numEntrada) {
                                DeltaW12!![i]!![j] = eta * entrada!![p]!![i] * DeltaE!![j] + alpha * DeltaW12!![i]!![j]
                                W12!![i]!![j] += DeltaW12!![i]!![j]
                            }
                        }

                        // Atualiza pesos W23
                        for (k in 1..numSaida) {
                            DeltaW23!![0]!![k] = eta * DeltaS!![k] + alpha * DeltaW23!![0]!![k]
                            W23!![0]!![k] += DeltaW23!![0]!![k]
                            for (j in 1..numEscondida) {
                                DeltaW23!![j]!![k] = eta * Escondida!![p]!![j] * DeltaS!![k] + alpha * DeltaW23!![j]!![k]
                                W23!![j]!![k] += DeltaW23!![j]!![k]
                            }
                        }
                    }

                    if (epoca % modEpocaDisplay == 0 || epoca == numIteracoes) {
                        val tempoIntermediario = java.time.Instant.now()
                        val tempoSec = java.time.Duration.between(tempoInicial, tempoIntermediario).seconds
                        val linha = "NETWORK DATA - Epoca $epoca - Neuronios $numEscondida - Iteracoes $numIteracoes - Erro $Erro - Tempo Execucao $tempoSec [s].\n"
                        bw.append(linha)
                        println(linha)
                    }

                    epoca++
                }
            }
        }

        mtdObterErroTreinamento()
        mtdEscreverSaida(1)
        mtdFinalizarVetorMatriz()
        retorno = 1
        return retorno
    }

    fun mtdPausar() {
    }

    fun mtdSair() {
        System.exit(0)
    }

    @Throws(IOException::class)
    fun mtdTreinamentoRedeNeural(Escondida: Int, Iteracoes: Int, ErroLimite: Double) {
        tempoInicial = Instant.now()
        numEscondida = Escondida
        numIteracoes = Iteracoes
        erroLimite = ErroLimite

        if (mtdTreinarRedeNeural() == 1) {
            print("Rede treinada com sucesso.\n")
        } else {
            print("Ocorreram erros.\n")
        }
        tempoFinal = Instant.now()
        print(
            "Tempo decorrido para o treinamento da Rede Neural: " + Duration.between(tempoInicial, tempoFinal)
                .toSeconds() + " [s].\n"
        )

        // mtdPausar();
    }

    @Throws(IOException::class)
    fun mtdExecucaoRedeNeural(Escondida: Int, Iteracoes: Int) {
        tempoInicial = Instant.now()
        numEscondida = Escondida
        numIteracoes = Iteracoes

        if (mtdExecutarRedeNeural() == 1) {
            print("Rede executada com sucesso.\n")
        } else {
            print("Ocorreram erros.\n")
        }
        tempoFinal = Instant.now()
        print(
            "Tempo decorrido para a execucao da Rede Neural: " + Duration.between(tempoInicial, tempoFinal)
                .toSeconds() + " [s].\n"
        )

        // mtdPausar();
    }
}
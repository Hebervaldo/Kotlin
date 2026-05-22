package prjRedeNeuralKotlin

import java.io.*

class clsArquivoTexto {

    fun mtdLerArquivoTexto(enderecoArquivo: String): String {
        val sb = StringBuilder()

        BufferedReader(FileReader(enderecoArquivo)).use { br ->
            var strLinha: String? = br.readLine()
            while (strLinha != null) {
                sb.append(strLinha)
                strLinha = br.readLine()
            }
        }

        return sb.toString()
    }

    fun mtdEscreverArquivoTexto(enderecoArquivo: String, texto: String): Boolean {
        return try {
            BufferedWriter(FileWriter(enderecoArquivo)).use { bw ->
                bw.write(texto)
            }
            true
        } catch (ex: IOException) {
            println("Excecao: $ex")
            false
        }
    }
}
package prjRedeNeuralKotlin

import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.IOException
import java.time.Duration
import java.time.Instant

class mnRedeNeural {
    companion object {
        private val objRedeNeural = clsRedeNeural()

        @Throws(IOException::class)
        @JvmStatic
        fun mtdPadrao() {
            val reader = BufferedReader(InputStreamReader(System.`in`))
            var opcao: Int

            do {
                println("Menu Rede Neural - Escolha uma opcao")
                println("0. Treinar a Rede Neural")
                println("1. Executar a Rede Neural")
                println("2. Sair.")

                opcao = reader.readLine().toIntOrNull() ?: -1

                when (opcao) {
                    0 -> {
                        println("Digite o numero de neuronios da Rede Neural:")
                        objRedeNeural.numEscondida = reader.readLine().toInt()

                        println("Digite o numero de iteracoes da Rede Neural:")
                        objRedeNeural.numIteracoes = reader.readLine().toInt()

                        println("Digite o erro limite:")
                        objRedeNeural.erroLimite = reader.readLine().toDouble()

                        objRedeNeural.tempoInicial = Instant.now()
                        if (objRedeNeural.mtdTreinarRedeNeural() == 1) {
                            println("Rede treinada com sucesso.")
                        } else {
                            println("Ocorreram erros.")
                        }
                        objRedeNeural.tempoFinal = Instant.now()
                        println(
                            "Tempo decorrido para o treinamento da Rede Neural: " +
                                    Duration.between(objRedeNeural.tempoInicial, objRedeNeural.tempoFinal).seconds +
                                    " [s]."
                        )

                        objRedeNeural.mtdEscreverNumeroNeuronios()
                        objRedeNeural.primeiraExecucao = 0
                    }

                    1 -> {
                        objRedeNeural.mtdObterNumeroNeuronios()
                        if (objRedeNeural.numEscondida <= 0 && objRedeNeural.primeiraExecucao == 1) {
                            println("Digite o numero de neuronios da Rede Neural:")
                            objRedeNeural.numEscondida = reader.readLine().toInt()
                            objRedeNeural.mtdEscreverNumeroNeuronios()
                        }
                        objRedeNeural.numIteracoes = 1

                        objRedeNeural.tempoInicial = Instant.now()
                        if (objRedeNeural.mtdExecutarRedeNeural() == 1) {
                            println("Rede executada com sucesso.")
                        } else {
                            println("Ocorreram erros.")
                        }
                        objRedeNeural.tempoFinal = Instant.now()
                        println(
                            "Tempo decorrido para a execucao da Rede Neural: " +
                                    Duration.between(objRedeNeural.tempoInicial, objRedeNeural.tempoFinal).seconds +
                                    " [s]."
                        )

                        objRedeNeural.primeiraExecucao = 0
                    }

                    2 -> {
                        objRedeNeural.mtdSair()
                    }

                    else -> {
                        println("Digite uma opcao valida.")
                    }
                }

                objRedeNeural.mtdPausar()
            } while (opcao != 2)
        }

        @JvmStatic
        @Throws(IOException::class)
        fun main(args: Array<String>) {
            when (args.size) {
                2 -> {
                    if (args[1].toInt() <= 0) {
                        objRedeNeural.mtdObterNumeroNeuronios()
                    } else {
                        objRedeNeural.numEscondida = args[1].toInt()
                    }
                    objRedeNeural.mtdExecucaoRedeNeural(objRedeNeural.numEscondida, 1)
                    objRedeNeural.mtdEscreverNumeroNeuronios()
                }

                4 -> {
                    objRedeNeural.mtdTreinamentoRedeNeural(
                        args[1].toInt(),
                        args[2].toInt(),
                        args[3].toDouble()
                    )
                    objRedeNeural.mtdEscreverNumeroNeuronios()
                }

                else -> {
                    mtdPadrao()
                }
            }
        }
    }
}
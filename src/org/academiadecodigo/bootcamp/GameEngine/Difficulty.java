package org.academiadecodigo.bootcamp.GameEngine;

/**
 * Valores que controlam a dificuldade do jogo, todos num só sítio.
 *
 * A versão de 2018 era praticamente impossível: 40 inimigos ao mesmo tempo,
 * rápidos e com dano acumulado em cada ciclo. Para voltar ao original,
 * usar 1.0, 1.0, 40 e 0.
 */
public final class Difficulty {

    /** Multiplicador da velocidade dos inimigos (1.0 = original). */
    public static final double ENEMY_SPEED = 0.6;

    /** Multiplicador do dano dos inimigos (1.0 = original). */
    public static final double ENEMY_DAMAGE = 0.5;

    /** Número máximo de inimigos ativos por vaga (original: 40). */
    public static final int MAX_ACTIVE_ENEMIES = 20;

    /**
     * Ciclos (de ~20 ms) em que o jogador fica invulnerável depois de levar
     * um toque, para o dano de vários inimigos não se somar de uma vez.
     * 30 ciclos são cerca de 0,6 segundos (original: 0).
     */
    public static final int INVULNERABLE_CYCLES = 30;

    private Difficulty() {
    }
}

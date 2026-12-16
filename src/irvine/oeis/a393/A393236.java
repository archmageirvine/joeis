package irvine.oeis.a393;

import irvine.oeis.SpiralKnightGame;

/**
 * A393236 Consider the square spiral with its cells numbered starting at 0. Two players, Black and Red, take turns. When it is Black's turn, he places a knight at the smallest unoccupied cell not attacked by an existing Red knight, and when it is Red's turn, she places a knight at the smallest unoccupied cell not attacked by an existing Black knight. a(n) gives the number of pieces among the first n with a record index when placed, minus the others.
 * @author Gregory Morse
 */
public class A393236 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A393236() {
    super(1, 2, Rule.STANDARD, Output.RECORDS, 0);
  }
}

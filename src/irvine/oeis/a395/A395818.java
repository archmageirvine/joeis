package irvine.oeis.a395;

import irvine.oeis.SpiralKnightGame;

/**
 * A395818 Consider the square spiral with its cells numbered starting at 0. Two players, Black and Red, take turns. When it is Black's turn, he places a knight at the smallest unoccupied cell not attacked by an existing Red knight, and when it is Red's turn, she places a knight at the smallest unoccupied cell not attacked by an existing Black knight. a(n) gives, among the first n pieces, the number of Black pieces with a record index when placed minus the number of Red pieces with a record index when placed.
 * @author Gregory Morse
 */
public class A395818 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A395818() {
    super(1, 2, Rule.STANDARD, Output.RECORD_BALANCE, 0);
  }
}

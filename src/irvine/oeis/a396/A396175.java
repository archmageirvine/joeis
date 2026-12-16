package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396175 Consider the square spiral with its cells numbered starting at 0. Seven players take turns and place knights at the smallest unoccupied cell not attacked by an existing knight of a different player; a(n) = k if the n-th cell has been occupied at the k-th turn, a(n) = 0 otherwise.
 * @author Gregory Morse
 */
public class A396175 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396175() {
    super(0, 7, Rule.STANDARD, Output.TURN, 0);
  }
}

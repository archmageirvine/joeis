package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396173 Consider the square spiral with its cells numbered starting at 0. Seven players take turns and place knights at the smallest unoccupied cell not attacked by an existing knight of a different player. Sequence lists squares occupied by the seventh player.
 * @author Gregory Morse
 */
public class A396173 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396173() {
    super(1, 7, Rule.STANDARD, Output.POSITION, 6);
  }
}

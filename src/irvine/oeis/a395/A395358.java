package irvine.oeis.a395;

import irvine.oeis.SpiralKnightGame;

/**
 * A395358 Number of black knights in the n-th shell of the spiral of black and red knights (as in A392177, A392178, A395355, A395357).
 * @author Gregory Morse
 */
public class A395358 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A395358() {
    super(0, 2, Rule.STANDARD, Output.SHELL, 0);
  }
}

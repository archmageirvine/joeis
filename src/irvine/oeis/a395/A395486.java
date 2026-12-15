package irvine.oeis.a395;

import irvine.oeis.SpiralKnightGame;

/**
 * A395486
 * @author Gregory Morse
 */
public class A395486 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A395486() {
    super(0, 2, Rule.STANDARD, Output.SIGNED_TURN, 0);
  }
}

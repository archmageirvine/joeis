package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396128
 * @author Gregory Morse
 */
public class A396128 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396128() {
    super(0, 5, Rule.STANDARD, Output.TURN, 0);
  }
}

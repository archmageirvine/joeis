package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396121
 * @author Gregory Morse
 */
public class A396121 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396121() {
    super(0, 4, Rule.STANDARD, Output.TURN, 0);
  }
}

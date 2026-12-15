package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396166
 * @author Gregory Morse
 */
public class A396166 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396166() {
    super(0, 6, Rule.STANDARD, Output.TURN, 0);
  }
}

package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396131
 * @author Gregory Morse
 */
public class A396131 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396131() {
    super(1, 6, Rule.STANDARD, Output.POSITION, 2);
  }
}

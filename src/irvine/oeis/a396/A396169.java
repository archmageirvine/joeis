package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396169
 * @author Gregory Morse
 */
public class A396169 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396169() {
    super(1, 7, Rule.STANDARD, Output.POSITION, 2);
  }
}

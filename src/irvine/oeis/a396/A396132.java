package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396132
 * @author Gregory Morse
 */
public class A396132 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396132() {
    super(1, 6, Rule.STANDARD, Output.POSITION, 3);
  }
}

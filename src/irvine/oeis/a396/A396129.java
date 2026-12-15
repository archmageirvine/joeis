package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396129
 * @author Gregory Morse
 */
public class A396129 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396129() {
    super(1, 6, Rule.STANDARD, Output.POSITION, 0);
  }
}

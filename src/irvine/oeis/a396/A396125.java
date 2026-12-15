package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396125
 * @author Gregory Morse
 */
public class A396125 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396125() {
    super(1, 5, Rule.STANDARD, Output.POSITION, 3);
  }
}

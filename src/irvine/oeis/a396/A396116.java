package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396116
 * @author Gregory Morse
 */
public class A396116 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396116() {
    super(1, 4, Rule.STANDARD, Output.POSITION, 0);
  }
}

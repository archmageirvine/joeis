package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396134
 * @author Gregory Morse
 */
public class A396134 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396134() {
    super(1, 6, Rule.STANDARD, Output.POSITION, 5);
  }
}

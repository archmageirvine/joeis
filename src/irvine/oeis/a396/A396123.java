package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396123
 * @author Gregory Morse
 */
public class A396123 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396123() {
    super(1, 5, Rule.STANDARD, Output.POSITION, 1);
  }
}

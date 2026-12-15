package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396117
 * @author Gregory Morse
 */
public class A396117 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396117() {
    super(1, 4, Rule.STANDARD, Output.POSITION, 1);
  }
}

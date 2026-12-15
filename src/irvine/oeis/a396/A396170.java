package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396170
 * @author Gregory Morse
 */
public class A396170 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396170() {
    super(1, 7, Rule.STANDARD, Output.POSITION, 3);
  }
}

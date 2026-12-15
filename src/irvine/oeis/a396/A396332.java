package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396332
 * @author Gregory Morse
 */
public class A396332 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396332() {
    super(1, 3, Rule.CYCLIC, Output.POSITION, 2);
  }
}

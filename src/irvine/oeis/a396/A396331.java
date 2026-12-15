package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396331
 * @author Gregory Morse
 */
public class A396331 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396331() {
    super(1, 3, Rule.CYCLIC, Output.POSITION, 1);
  }
}

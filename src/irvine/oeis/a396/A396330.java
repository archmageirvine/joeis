package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396330
 * @author Gregory Morse
 */
public class A396330 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396330() {
    super(1, 3, Rule.CYCLIC, Output.POSITION, 0);
  }
}

package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396186
 * @author Gregory Morse
 */
public class A396186 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396186() {
    super(0, 2, Rule.FORWARD, Output.POSITION, 1);
  }
}

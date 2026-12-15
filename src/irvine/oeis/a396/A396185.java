package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396185
 * @author Gregory Morse
 */
public class A396185 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396185() {
    super(0, 2, Rule.FORWARD, Output.POSITION, 0);
  }
}

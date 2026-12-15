package irvine.oeis.a395;

import irvine.oeis.SpiralKnightGame;

/**
 * A395646
 * @author Gregory Morse
 */
public class A395646 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A395646() {
    super(1, 3, Rule.STANDARD, Output.POSITION, 1);
  }
}

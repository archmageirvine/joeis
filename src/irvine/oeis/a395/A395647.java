package irvine.oeis.a395;

import irvine.oeis.SpiralKnightGame;

/**
 * A395647
 * @author Gregory Morse
 */
public class A395647 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A395647() {
    super(1, 3, Rule.STANDARD, Output.POSITION, 2);
  }
}

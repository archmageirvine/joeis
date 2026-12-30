package irvine.oeis.a307;

import irvine.oeis.GreedySquareSpiral;

/**
 * A307282 Sprague-Grundy values for Maharaja Nim on the counterclockwise square spiral.
 * @author Gregory Morse
 */
public class A307282 extends GreedySquareSpiral {

  /** Construct the sequence. */
  public A307282() {
    super(0, 0, Rule.MAHARAJA);
  }
}

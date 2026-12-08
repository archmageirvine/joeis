package irvine.oeis.a400;

import irvine.oeis.SquareDistancePrefixSequence;

/**
 * A400101 Among A377091(0), ..., A377091(n-1), there are a(n) terms at square distance from A377091(n).
 * @author Gregory Morse
 */
public class A400101 extends SquareDistancePrefixSequence {

  /** Construct the sequence. */
  public A400101() {
    super(0, Measure.SQUARE_NEIGHBORS);
  }
}

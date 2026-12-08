package irvine.oeis.a398;

import irvine.oeis.SquareDistancePrefixSequence;

/**
 * A398504 The number of nonnegative terms in the sequence S(n) defined in A398498 that are not in row n of A398498.
 * @author Gregory Morse
 */
public class A398504 extends SquareDistancePrefixSequence {

  /** Construct the sequence. */
  public A398504() {
    super(0, Measure.POSITIVE_OUTSIDE);
  }
}

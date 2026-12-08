package irvine.oeis.a398;

import irvine.oeis.SquareDistancePrefixSequence;

/**
 * A398506 Total number of terms in the sequence S(n) defined in A398498 that are not in row n of A398498.
 * @author Gregory Morse
 */
public class A398506 extends SquareDistancePrefixSequence {

  /** Construct the sequence. */
  public A398506() {
    super(0, Measure.TOTAL_OUTSIDE);
  }
}

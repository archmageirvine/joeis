package irvine.oeis.a398;

import irvine.oeis.SquareDistancePrefixSequence;

/**
 * A398505 The number of nonpositive terms in the sequence S(n) defined in A398498 that are not in row n of A398498.
 * @author Gregory Morse
 */
public class A398505 extends SquareDistancePrefixSequence {

  /** Construct the sequence. */
  public A398505() {
    super(0, Measure.NEGATIVE_OUTSIDE);
  }
}

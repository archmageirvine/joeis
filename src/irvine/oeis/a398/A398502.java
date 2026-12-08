package irvine.oeis.a398;

import irvine.oeis.SquareDistancePrefixSequence;

/**
 * A398502 Number of nonnegative terms in the sequence S(n) defined in A398498.
 * @author Gregory Morse
 */
public class A398502 extends SquareDistancePrefixSequence {

  /** Construct the sequence. */
  public A398502() {
    super(0, Measure.NONNEGATIVE);
  }
}

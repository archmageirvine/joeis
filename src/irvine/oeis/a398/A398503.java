package irvine.oeis.a398;

import irvine.oeis.SquareDistancePrefixSequence;

/**
 * A398503 Number of nonpositive terms in the sequence S(n) defined in A398498.
 * @author Gregory Morse
 */
public class A398503 extends SquareDistancePrefixSequence {

  /** Construct the sequence. */
  public A398503() {
    super(0, Measure.NONPOSITIVE);
  }
}

package irvine.oeis.a398;

import irvine.oeis.SquareDistancePrefixSequence;

/**
 * A398501 Number of terms in row n of triangle A398498.
 * @author Gregory Morse
 */
public class A398501 extends SquareDistancePrefixSequence {

  /** Construct the sequence. */
  public A398501() {
    super(0, Measure.CENTRAL_LENGTH);
  }
}

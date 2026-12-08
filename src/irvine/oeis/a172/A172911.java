package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172911 Number of 2*n X n 0..6 arrays with row sums 7 and column sums 14.
 * @author Gregory Morse
 */
public class A172911 extends LambdaSequence {

  /** Construct the sequence. */
  public A172911() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(2 * n), Math.toIntExact(n), 7, 14, 6));
  }
}

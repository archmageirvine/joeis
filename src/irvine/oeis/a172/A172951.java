package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172951 Number of 2*n X n 0..8 arrays with row sums 8 and column sums 16.
 * @author Gregory Morse
 */
public class A172951 extends LambdaSequence {

  /** Construct the sequence. */
  public A172951() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(2 * n), Math.toIntExact(n), 8, 16, 8));
  }
}

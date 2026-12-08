package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172878 Number of 2*n X n 0..5 arrays with row sums 7 and column sums 14.
 * @author Gregory Morse
 */
public class A172878 extends LambdaSequence {

  /** Construct the sequence. */
  public A172878() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(2 * n), Math.toIntExact(n), 7, 14, 5));
  }
}

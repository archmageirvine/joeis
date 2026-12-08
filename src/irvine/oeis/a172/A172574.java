package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172574 Number of 3*n X 2*n 0..1 arrays with row sums 6 and column sums 9.
 * @author Gregory Morse
 */
public class A172574 extends LambdaSequence {

  /** Construct the sequence. */
  public A172574() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(3 * n), Math.toIntExact(2 * n), 6, 9, 1));
  }
}

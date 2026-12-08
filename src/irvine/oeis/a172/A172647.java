package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172647 Number of 2*n X n 0..2 arrays with row sums 6 and column sums 12.
 * @author Gregory Morse
 */
public class A172647 extends LambdaSequence {

  /** Construct the sequence. */
  public A172647() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(2 * n), Math.toIntExact(n), 6, 12, 2));
  }
}

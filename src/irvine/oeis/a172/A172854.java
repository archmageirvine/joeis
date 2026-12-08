package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172854 Number of n X n 0..5 arrays with row sums 13 and column sums 13.
 * @author Gregory Morse
 */
public class A172854 extends LambdaSequence {

  /** Construct the sequence. */
  public A172854() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), 13, 13, 5));
  }
}

package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172825 Number of 2*n X n 0..4 arrays with row sums 8 and column sums 16.
 * @author Gregory Morse
 */
public class A172825 extends LambdaSequence {

  /** Construct the sequence. */
  public A172825() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(2 * n), Math.toIntExact(n), 8, 16, 4));
  }
}

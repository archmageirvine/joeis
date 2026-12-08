package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172882 Number of 3*n X n 0..5 arrays with row sums 6 and column sums 18.
 * @author Gregory Morse
 */
public class A172882 extends LambdaSequence {

  /** Construct the sequence. */
  public A172882() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(3 * n), Math.toIntExact(n), 6, 18, 5));
  }
}

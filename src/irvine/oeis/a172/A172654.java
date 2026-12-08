package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172654 Number of 2*n X n 0..2 arrays with row sums 8 and column sums 16.
 * @author Gregory Morse
 */
public class A172654 extends LambdaSequence {

  /** Construct the sequence. */
  public A172654() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(2 * n), Math.toIntExact(n), 8, 16, 2));
  }
}

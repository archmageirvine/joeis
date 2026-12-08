package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172811 Number of n X n 0..4 arrays with row sums 6 and column sums 6.
 * @author Gregory Morse
 */
public class A172811 extends LambdaSequence {

  /** Construct the sequence. */
  public A172811() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), 6, 6, 4));
  }
}

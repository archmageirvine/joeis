package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172874 Number of 2*n X n 0..5 arrays with row sums 6 and column sums 12.
 * @author Gregory Morse
 */
public class A172874 extends LambdaSequence {

  /** Construct the sequence. */
  public A172874() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(2 * n), Math.toIntExact(n), 6, 12, 5));
  }
}

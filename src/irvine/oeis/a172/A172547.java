package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172547 Number of 2*n X n 0..1 arrays with row sums 5 and column sums 10.
 * @author Gregory Morse
 */
public class A172547 extends LambdaSequence {

  /** Construct the sequence. */
  public A172547() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(2 * n), Math.toIntExact(n), 5, 10, 1));
  }
}

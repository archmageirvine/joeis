package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172750 Number of 2*n X n 0..3 arrays with row sums 5 and column sums 10.
 * @author Gregory Morse
 */
public class A172750 extends LambdaSequence {

  /** Construct the sequence. */
  public A172750() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(2 * n), Math.toIntExact(n), 5, 10, 3));
  }
}

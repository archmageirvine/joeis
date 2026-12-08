package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172754 Number of 2*n X n 0..3 arrays with row sums 10 and column sums 20.
 * @author Gregory Morse
 */
public class A172754 extends LambdaSequence {

  /** Construct the sequence. */
  public A172754() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(2 * n), Math.toIntExact(n), 10, 20, 3));
  }
}

package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172836 Number of 3*n X n 0..4 arrays with row sums 6 and column sums 18.
 * @author Gregory Morse
 */
public class A172836 extends LambdaSequence {

  /** Construct the sequence. */
  public A172836() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(3 * n), Math.toIntExact(n), 6, 18, 4));
  }
}

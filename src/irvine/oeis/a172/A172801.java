package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172801 Number of n X n 0..4 arrays with row sums 7 and column sums 7.
 * @author Gregory Morse
 */
public class A172801 extends LambdaSequence {

  /** Construct the sequence. */
  public A172801() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), 7, 7, 4));
  }
}

package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172883 Number of 3*n X n 0..5 arrays with row sums 7 and column sums 21.
 * @author Gregory Morse
 */
public class A172883 extends LambdaSequence {

  /** Construct the sequence. */
  public A172883() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(3 * n), Math.toIntExact(n), 7, 21, 5));
  }
}

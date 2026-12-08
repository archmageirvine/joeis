package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172877 Number of 2*n X n 0..5 arrays with row sums 5 and column sums 10.
 * @author Gregory Morse
 */
public class A172877 extends LambdaSequence {

  /** Construct the sequence. */
  public A172877() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(2 * n), Math.toIntExact(n), 5, 10, 5));
  }
}

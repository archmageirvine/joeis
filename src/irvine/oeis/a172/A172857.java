package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172857 Number of n X n 0..5 arrays with row sums 11 and column sums 11.
 * @author Gregory Morse
 */
public class A172857 extends LambdaSequence {

  /** Construct the sequence. */
  public A172857() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), 11, 11, 5));
  }
}

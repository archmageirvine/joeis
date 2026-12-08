package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172732 Number of n X n 0..3 arrays with row sums 12 and column sums 12.
 * @author Gregory Morse
 */
public class A172732 extends LambdaSequence {

  /** Construct the sequence. */
  public A172732() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), 12, 12, 3));
  }
}

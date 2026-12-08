package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172855 Number of n X n 0..5 arrays with row sums 6 and column sums 6.
 * @author Gregory Morse
 */
public class A172855 extends LambdaSequence {

  /** Construct the sequence. */
  public A172855() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), 6, 6, 5));
  }
}

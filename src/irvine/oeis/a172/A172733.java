package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172733 Number of n X n 0..3 arrays with row sums 8 and column sums 8.
 * @author Gregory Morse
 */
public class A172733 extends LambdaSequence {

  /** Construct the sequence. */
  public A172733() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), 8, 8, 3));
  }
}

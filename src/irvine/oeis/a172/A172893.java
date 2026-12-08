package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172893 Number of n X n 0..6 arrays with row sums 9 and column sums 9.
 * @author Gregory Morse
 */
public class A172893 extends LambdaSequence {

  /** Construct the sequence. */
  public A172893() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), 9, 9, 6));
  }
}

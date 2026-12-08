package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172766 Number of 3*n X n 0..3 arrays with row sums 5 and column sums 15.
 * @author Gregory Morse
 */
public class A172766 extends LambdaSequence {

  /** Construct the sequence. */
  public A172766() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(3 * n), Math.toIntExact(n), 5, 15, 3));
  }
}

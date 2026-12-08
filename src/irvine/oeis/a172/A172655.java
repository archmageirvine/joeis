package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172655 Number of 2*n X n 0..2 arrays with row sums 12 and column sums 24.
 * @author Gregory Morse
 */
public class A172655 extends LambdaSequence {

  /** Construct the sequence. */
  public A172655() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(2 * n), Math.toIntExact(n), 12, 24, 2));
  }
}

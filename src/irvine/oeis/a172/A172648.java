package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172648 Number of 2*n X n 0..2 arrays with row sums 9 and column sums 18.
 * @author Gregory Morse
 */
public class A172648 extends LambdaSequence {

  /** Construct the sequence. */
  public A172648() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(2 * n), Math.toIntExact(n), 9, 18, 2));
  }
}

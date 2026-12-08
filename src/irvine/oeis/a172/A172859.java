package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172859 Number of n X n 0..5 arrays with row sums 8 and column sums 8.
 * @author Gregory Morse
 */
public class A172859 extends LambdaSequence {

  /** Construct the sequence. */
  public A172859() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), 8, 8, 5));
  }
}

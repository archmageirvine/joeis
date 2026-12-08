package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172809 Number of n X n 0..4 arrays with row sums 5 and column sums 5.
 * @author Gregory Morse
 */
public class A172809 extends LambdaSequence {

  /** Construct the sequence. */
  public A172809() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), 5, 5, 4));
  }
}

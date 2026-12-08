package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172625 Number of n X n 0..2 arrays with row sums 5 and column sums 5.
 * @author Gregory Morse
 */
public class A172625 extends LambdaSequence {

  /** Construct the sequence. */
  public A172625() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), 5, 5, 2));
  }
}

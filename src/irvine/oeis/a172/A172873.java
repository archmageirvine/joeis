package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172873 Number of n X n 0..5 arrays with row sums n and column sums n.
 * @author Gregory Morse
 */
public class A172873 extends LambdaSequence {

  /** Construct the sequence. */
  public A172873() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), Math.toIntExact(n), Math.toIntExact(n), 5));
  }
}

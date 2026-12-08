package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172802 Number of n X n 0..4 arrays with row sums 16 and column sums 16.
 * @author Gregory Morse
 */
public class A172802 extends LambdaSequence {

  /** Construct the sequence. */
  public A172802() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), 16, 16, 4));
  }
}

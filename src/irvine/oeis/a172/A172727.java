package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172727 Number of n X n 0..3 arrays with row sums 17 and column sums 17.
 * @author Gregory Morse
 */
public class A172727 extends LambdaSequence {

  /** Construct the sequence. */
  public A172727() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), 17, 17, 3));
  }
}

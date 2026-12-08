package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172953 Number of n X n 0..9 arrays with row sums 15 and column sums 15.
 * @author Gregory Morse
 */
public class A172953 extends LambdaSequence {

  /** Construct the sequence. */
  public A172953() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), 15, 15, 9));
  }
}

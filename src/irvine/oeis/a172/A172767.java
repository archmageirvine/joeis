package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172767 Number of 3*n X n 0..3 arrays with row sums 6 and column sums 18.
 * @author Gregory Morse
 */
public class A172767 extends LambdaSequence {

  /** Construct the sequence. */
  public A172767() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(3 * n), Math.toIntExact(n), 6, 18, 3));
  }
}

package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172904 Number of n X 6 0..6 arrays with row sums 6 and column sums n.
 * @author Gregory Morse
 */
public class A172904 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172904() {
    super(1, 6, 6, 1, 6, 1);
  }
}

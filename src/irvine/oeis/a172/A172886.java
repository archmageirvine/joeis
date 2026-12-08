package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172886 Number of 3*n X 9 0..5 arrays with row sums 6 and column sums 2*n.
 * @author Gregory Morse
 */
public class A172886 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172886() {
    super(1, 9, 5, 3, 6, 2);
  }
}

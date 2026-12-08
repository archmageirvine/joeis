package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172916 Number of 3*n X 9 0..6 arrays with row sums 6 and column sums 2*n.
 * @author Gregory Morse
 */
public class A172916 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172916() {
    super(1, 9, 6, 3, 6, 2);
  }
}

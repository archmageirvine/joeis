package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172913 Number of 2*n X 14 0..6 arrays with row sums 7 and column sums n.
 * @author Gregory Morse
 */
public class A172913 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172913() {
    super(1, 14, 6, 2, 7, 1);
  }
}

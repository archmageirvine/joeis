package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172845 Number of 4*n X 8 0..4 arrays with row sums 6 and column sums 3*n.
 * @author Gregory Morse
 */
public class A172845 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172845() {
    super(1, 8, 4, 4, 6, 3);
  }
}

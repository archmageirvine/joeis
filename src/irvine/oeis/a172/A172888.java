package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172888 Number of 4*n X 8 0..5 arrays with row sums 6 and column sums 3*n.
 * @author Gregory Morse
 */
public class A172888 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172888() {
    super(1, 8, 5, 4, 6, 3);
  }
}

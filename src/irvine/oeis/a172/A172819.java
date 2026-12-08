package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172819 Number of n X 9 0..4 arrays with row sums 9 and column sums n.
 * @author Gregory Morse
 */
public class A172819 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172819() {
    super(1, 9, 4, 1, 9, 1);
  }
}

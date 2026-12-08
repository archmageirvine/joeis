package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172947 Number of n X 8 0..8 arrays with row sums 8 and column sums n.
 * @author Gregory Morse
 */
public class A172947 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172947() {
    super(1, 8, 8, 1, 8, 1);
  }
}

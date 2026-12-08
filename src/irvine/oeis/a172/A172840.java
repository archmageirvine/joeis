package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172840 Number of 3*n X 9 0..4 arrays with row sums 6 and column sums 2*n.
 * @author Gregory Morse
 */
public class A172840 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172840() {
    super(1, 9, 4, 3, 6, 2);
  }
}

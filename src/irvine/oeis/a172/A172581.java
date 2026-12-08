package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172581 Number of 4*n X 20 0..1 arrays with row sums 5 and column sums n.
 * @author Gregory Morse
 */
public class A172581 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172581() {
    super(1, 20, 1, 4, 5, 1);
  }
}

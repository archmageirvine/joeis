package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172781 Number of 4*n X 8 0..3 arrays with row sums 6 and column sums 3*n.
 * @author Gregory Morse
 */
public class A172781 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172781() {
    super(1, 8, 3, 4, 6, 3);
  }
}

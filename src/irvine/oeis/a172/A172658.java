package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172658 Number of 2*n X 14 0..2 arrays with row sums 7 and column sums n.
 * @author Gregory Morse
 */
public class A172658 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172658() {
    super(1, 14, 2, 2, 7, 1);
  }
}

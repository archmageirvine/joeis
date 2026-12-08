package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172830 Number of 2*n X 12 0..4 arrays with row sums 6 and column sums n.
 * @author Gregory Morse
 */
public class A172830 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172830() {
    super(1, 12, 4, 2, 6, 1);
  }
}

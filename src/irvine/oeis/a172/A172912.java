package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172912 Number of 2*n X 12 0..6 arrays with row sums 6 and column sums n.
 * @author Gregory Morse
 */
public class A172912 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172912() {
    super(1, 12, 6, 2, 6, 1);
  }
}

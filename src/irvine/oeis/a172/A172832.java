package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172832 Number of 2*n X 14 0..4 arrays with row sums 7 and column sums n.
 * @author Gregory Morse
 */
public class A172832 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172832() {
    super(1, 14, 4, 2, 7, 1);
  }
}

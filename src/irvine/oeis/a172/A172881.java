package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172881 Number of 2*n X 14 0..5 arrays with row sums 7 and column sums n.
 * @author Gregory Morse
 */
public class A172881 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172881() {
    super(1, 14, 5, 2, 7, 1);
  }
}

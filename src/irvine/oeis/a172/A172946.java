package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172946 Number of n X 11 0..8 arrays with row sums 11 and column sums n.
 * @author Gregory Morse
 */
public class A172946 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172946() {
    super(1, 11, 8, 1, 11, 1);
  }
}

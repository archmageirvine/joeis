package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172902 Number of n X 11 0..6 arrays with row sums 11 and column sums n.
 * @author Gregory Morse
 */
public class A172902 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172902() {
    super(1, 11, 6, 1, 11, 1);
  }
}

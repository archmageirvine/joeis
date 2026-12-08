package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172905 Number of n X 8 0..6 arrays with row sums 8 and column sums n.
 * @author Gregory Morse
 */
public class A172905 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172905() {
    super(1, 8, 6, 1, 8, 1);
  }
}

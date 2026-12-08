package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172813 Number of n X 7 0..4 arrays with row sums 7 and column sums n.
 * @author Gregory Morse
 */
public class A172813 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172813() {
    super(1, 7, 4, 1, 7, 1);
  }
}

package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172814 Number of n X 6 0..4 arrays with row sums 6 and column sums n.
 * @author Gregory Morse
 */
public class A172814 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172814() {
    super(1, 6, 4, 1, 6, 1);
  }
}

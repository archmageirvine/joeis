package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172901 Number of n X 9 0..6 arrays with row sums 9 and column sums n.
 * @author Gregory Morse
 */
public class A172901 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172901() {
    super(1, 9, 6, 1, 9, 1);
  }
}

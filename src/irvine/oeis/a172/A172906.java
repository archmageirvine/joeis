package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172906 Number of n X 12 0..6 arrays with row sums 12 and column sums n.
 * @author Gregory Morse
 */
public class A172906 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172906() {
    super(1, 12, 6, 1, 12, 1);
  }
}

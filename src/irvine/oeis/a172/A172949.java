package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172949 Number of n X 12 0..8 arrays with row sums 12 and column sums n.
 * @author Gregory Morse
 */
public class A172949 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172949() {
    super(1, 12, 8, 1, 12, 1);
  }
}

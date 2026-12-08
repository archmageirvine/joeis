package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172870 Number of n X 12 0..5 arrays with row sums 12 and column sums n.
 * @author Gregory Morse
 */
public class A172870 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172870() {
    super(1, 12, 5, 1, 12, 1);
  }
}

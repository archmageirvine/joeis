package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172917 Number of 4*n X 8 0..6 arrays with row sums 6 and column sums 3*n.
 * @author Gregory Morse
 */
public class A172917 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172917() {
    super(1, 8, 6, 4, 6, 3);
  }
}

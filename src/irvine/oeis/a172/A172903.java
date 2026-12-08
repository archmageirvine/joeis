package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172903 Number of n X 7 0..6 arrays with row sums 7 and column sums n.
 * @author Gregory Morse
 */
public class A172903 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172903() {
    super(1, 7, 6, 1, 7, 1);
  }
}

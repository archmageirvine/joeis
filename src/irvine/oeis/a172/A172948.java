package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172948 Number of n X 10 0..8 arrays with row sums 10 and column sums n.
 * @author Gregory Morse
 */
public class A172948 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172948() {
    super(1, 10, 8, 1, 10, 1);
  }
}

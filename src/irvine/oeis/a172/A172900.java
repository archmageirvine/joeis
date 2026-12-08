package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172900 Number of n X 10 0..6 arrays with row sums 10 and column sums n.
 * @author Gregory Morse
 */
public class A172900 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172900() {
    super(1, 10, 6, 1, 10, 1);
  }
}

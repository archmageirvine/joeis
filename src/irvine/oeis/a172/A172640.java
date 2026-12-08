package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172640 Number of n X 12 0..2 arrays with row sums 12 and column sums n.
 * @author Gregory Morse
 */
public class A172640 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172640() {
    super(1, 12, 2, 1, 12, 1);
  }
}

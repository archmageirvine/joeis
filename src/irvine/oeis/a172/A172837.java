package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172837 Number of 3*n X 15 0..4 arrays with row sums 5 and column sums n.
 * @author Gregory Morse
 */
public class A172837 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172837() {
    super(1, 15, 4, 3, 5, 1);
  }
}

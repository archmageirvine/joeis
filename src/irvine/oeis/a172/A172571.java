package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172571 Number of 3*n X 15 0..1 arrays with row sums 5 and column sums n.
 * @author Gregory Morse
 */
public class A172571 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172571() {
    super(1, 15, 1, 3, 5, 1);
  }
}

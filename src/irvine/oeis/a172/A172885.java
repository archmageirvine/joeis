package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172885 Number of 3*n X 15 0..5 arrays with row sums 5 and column sums n.
 * @author Gregory Morse
 */
public class A172885 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172885() {
    super(1, 15, 5, 3, 5, 1);
  }
}

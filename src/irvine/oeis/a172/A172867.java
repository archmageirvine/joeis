package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172867 Number of n X 10 0..5 arrays with row sums 10 and column sums n.
 * @author Gregory Morse
 */
public class A172867 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172867() {
    super(1, 10, 5, 1, 10, 1);
  }
}

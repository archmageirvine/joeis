package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172831 Number of 2*n X 10 0..4 arrays with row sums 5 and column sums n.
 * @author Gregory Morse
 */
public class A172831 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172831() {
    super(1, 10, 4, 2, 5, 1);
  }
}

package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172773 Number of 3*n X 9 0..3 arrays with row sums 6 and column sums 2*n.
 * @author Gregory Morse
 */
public class A172773 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172773() {
    super(1, 9, 3, 3, 6, 2);
  }
}

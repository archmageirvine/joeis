package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172960 Number of n X 10 0..9 arrays with row sums 10 and column sums n.
 * @author Gregory Morse
 */
public class A172960 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172960() {
    super(1, 10, 9, 1, 10, 1);
  }
}

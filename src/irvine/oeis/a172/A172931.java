package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172931 Number of n X 7 0..7 arrays with row sums 7 and column sums n.
 * @author Gregory Morse
 */
public class A172931 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172931() {
    super(1, 7, 7, 1, 7, 1);
  }
}

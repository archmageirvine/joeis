package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172945 Number of n X 9 0..8 arrays with row sums 9 and column sums n.
 * @author Gregory Morse
 */
public class A172945 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172945() {
    super(1, 9, 8, 1, 9, 1);
  }
}

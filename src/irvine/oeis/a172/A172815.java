package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172815 Number of n X 8 0..4 arrays with row sums 8 and column sums n.
 * @author Gregory Morse
 */
public class A172815 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172815() {
    super(1, 8, 4, 1, 8, 1);
  }
}

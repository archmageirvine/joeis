package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172635 Number of n X 14 0..2 arrays with row sums 14 and column sums n.
 * @author Gregory Morse
 */
public class A172635 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172635() {
    super(1, 14, 2, 1, 14, 1);
  }
}

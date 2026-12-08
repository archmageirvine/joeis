package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172738 Number of n X 6 0..3 arrays with row sums 6 and column sums n.
 * @author Gregory Morse
 */
public class A172738 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172738() {
    super(1, 6, 3, 1, 6, 1);
  }
}

package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172820 Number of n X 12 0..4 arrays with row sums 12 and column sums n.
 * @author Gregory Morse
 */
public class A172820 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172820() {
    super(1, 12, 4, 1, 12, 1);
  }
}

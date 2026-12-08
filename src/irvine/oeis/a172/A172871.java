package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172871 Number of n X 9 0..5 arrays with row sums 9 and column sums n.
 * @author Gregory Morse
 */
public class A172871 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172871() {
    super(1, 9, 5, 1, 9, 1);
  }
}

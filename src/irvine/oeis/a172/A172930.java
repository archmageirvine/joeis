package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172930 Number of n X 10 0..7 arrays with row sums 10 and column sums n.
 * @author Gregory Morse
 */
public class A172930 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172930() {
    super(1, 10, 7, 1, 10, 1);
  }
}

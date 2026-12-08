package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172737 Number of n X 7 0..3 arrays with row sums 7 and column sums n.
 * @author Gregory Morse
 */
public class A172737 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172737() {
    super(1, 7, 3, 1, 7, 1);
  }
}

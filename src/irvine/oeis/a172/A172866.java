package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172866 Number of n X 8 0..5 arrays with row sums 8 and column sums n.
 * @author Gregory Morse
 */
public class A172866 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172866() {
    super(1, 8, 5, 1, 8, 1);
  }
}

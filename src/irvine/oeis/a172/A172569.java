package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172569 Number of 3*n X 18 0..1 arrays with row sums 6 and column sums n.
 * @author Gregory Morse
 */
public class A172569 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172569() {
    super(1, 18, 1, 3, 6, 1);
  }
}

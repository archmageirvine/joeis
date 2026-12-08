package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172744 Number of n X 9 0..3 arrays with row sums 9 and column sums n.
 * @author Gregory Morse
 */
public class A172744 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172744() {
    super(1, 9, 3, 1, 9, 1);
  }
}

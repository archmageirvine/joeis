package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172869 Number of n X 11 0..5 arrays with row sums 11 and column sums n.
 * @author Gregory Morse
 */
public class A172869 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172869() {
    super(1, 11, 5, 1, 11, 1);
  }
}

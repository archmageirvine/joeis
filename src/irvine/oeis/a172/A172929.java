package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172929 Number of n X 9 0..7 arrays with row sums 9 and column sums n.
 * @author Gregory Morse
 */
public class A172929 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172929() {
    super(1, 9, 7, 1, 9, 1);
  }
}

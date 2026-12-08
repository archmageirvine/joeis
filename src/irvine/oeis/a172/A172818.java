package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172818 Number of n X 11 0..4 arrays with row sums 11 and column sums n.
 * @author Gregory Morse
 */
public class A172818 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172818() {
    super(1, 11, 4, 1, 11, 1);
  }
}

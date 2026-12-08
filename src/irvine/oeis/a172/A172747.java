package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172747 Number of n X 11 0..3 arrays with row sums 11 and column sums n.
 * @author Gregory Morse
 */
public class A172747 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172747() {
    super(1, 11, 3, 1, 11, 1);
  }
}

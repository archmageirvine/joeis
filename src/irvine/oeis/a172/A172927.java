package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172927 Number of n X 12 0..7 arrays with row sums 12 and column sums n.
 * @author Gregory Morse
 */
public class A172927 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172927() {
    super(1, 12, 7, 1, 12, 1);
  }
}

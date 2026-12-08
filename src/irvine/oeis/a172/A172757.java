package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172757 Number of 2*n X 14 0..3 arrays with row sums 7 and column sums n.
 * @author Gregory Morse
 */
public class A172757 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172757() {
    super(1, 14, 3, 2, 7, 1);
  }
}

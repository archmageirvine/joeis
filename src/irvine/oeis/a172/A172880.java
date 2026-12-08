package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172880 Number of 2*n X 12 0..5 arrays with row sums 6 and column sums n.
 * @author Gregory Morse
 */
public class A172880 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172880() {
    super(1, 12, 5, 2, 6, 1);
  }
}

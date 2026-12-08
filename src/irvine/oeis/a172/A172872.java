package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172872 Number of n X 7 0..5 arrays with row sums 7 and column sums n.
 * @author Gregory Morse
 */
public class A172872 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172872() {
    super(1, 7, 5, 1, 7, 1);
  }
}

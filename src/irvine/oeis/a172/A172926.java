package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172926 Number of n X 11 0..7 arrays with row sums 11 and column sums n.
 * @author Gregory Morse
 */
public class A172926 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172926() {
    super(1, 11, 7, 1, 11, 1);
  }
}

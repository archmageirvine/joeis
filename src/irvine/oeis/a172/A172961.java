package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172961 Number of n X 9 0..9 arrays with row sums 9 and column sums n.
 * @author Gregory Morse
 */
public class A172961 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172961() {
    super(1, 9, 9, 1, 9, 1);
  }
}

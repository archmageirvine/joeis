package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172865 Number of n X 6 0..5 arrays with row sums 6 and column sums n.
 * @author Gregory Morse
 */
public class A172865 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172865() {
    super(1, 6, 5, 1, 6, 1);
  }
}

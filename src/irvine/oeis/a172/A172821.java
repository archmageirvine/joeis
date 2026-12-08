package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172821 Number of n X 5 0..4 arrays with row sums 5 and column sums n.
 * @author Gregory Morse
 */
public class A172821 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172821() {
    super(1, 5, 4, 1, 5, 1);
  }
}

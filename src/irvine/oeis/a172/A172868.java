package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172868 Number of n X 5 0..5 arrays with row sums 5 and column sums n.
 * @author Gregory Morse
 */
public class A172868 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172868() {
    super(1, 5, 5, 1, 5, 1);
  }
}

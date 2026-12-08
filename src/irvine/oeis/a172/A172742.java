package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172742 Number of n X 5 0..3 arrays with row sums 5 and column sums n.
 * @author Gregory Morse
 */
public class A172742 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172742() {
    super(1, 5, 3, 1, 5, 1);
  }
}

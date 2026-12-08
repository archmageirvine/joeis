package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172745 Number of n X 10 0..3 arrays with row sums 10 and column sums n.
 * @author Gregory Morse
 */
public class A172745 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172745() {
    super(1, 10, 3, 1, 10, 1);
  }
}

package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172879 Number of 2*n X 10 0..5 arrays with row sums 5 and column sums n.
 * @author Gregory Morse
 */
public class A172879 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172879() {
    super(1, 10, 5, 2, 5, 1);
  }
}

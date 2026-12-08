package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172746 Number of n X 13 0..3 arrays with row sums 13 and column sums n.
 * @author Gregory Morse
 */
public class A172746 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172746() {
    super(1, 13, 3, 1, 13, 1);
  }
}

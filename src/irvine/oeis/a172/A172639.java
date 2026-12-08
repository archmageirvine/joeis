package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172639 Number of n X 5 0..2 arrays with row sums 5 and column sums n.
 * @author Gregory Morse
 */
public class A172639 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172639() {
    super(1, 5, 2, 1, 5, 1);
  }
}

package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172817 Number of n X 10 0..4 arrays with row sums 10 and column sums n.
 * @author Gregory Morse
 */
public class A172817 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172817() {
    super(1, 10, 4, 1, 10, 1);
  }
}

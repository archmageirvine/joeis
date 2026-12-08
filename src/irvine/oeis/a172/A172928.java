package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172928 Number of n X 8 0..7 arrays with row sums 8 and column sums n.
 * @author Gregory Morse
 */
public class A172928 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172928() {
    super(1, 8, 7, 1, 8, 1);
  }
}

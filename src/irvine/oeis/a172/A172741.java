package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;

/**
 * A172741 Number of n X 12 0..3 arrays with row sums 12 and column sums n.
 * @author Gregory Morse
 */
public class A172741 extends FixedWidthMarginMatrix {

  /** Construct the sequence. */
  public A172741() {
    super(1, 12, 3, 1, 12, 1);
  }
}

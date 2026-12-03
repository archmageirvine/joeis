package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172778 Number of 4*n X 12 0..3 arrays with row sums 3 and column sums n.
 * @author Gregory Morse
 */
public class A172778 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172778() {
    super(1, 3, n -> 4 * n, n -> 12, n -> 3, n -> n);
  }
}

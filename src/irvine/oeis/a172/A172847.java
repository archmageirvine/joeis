package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172847 Number of 5*n X 20 0..4 arrays with row sums 4 and column sums n.
 * @author Gregory Morse
 */
public class A172847 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172847() {
    super(1, 4, n -> 5 * n, n -> 20, n -> 4, n -> n);
  }
}

package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172785 Number of 5*n X 20 0..3 arrays with row sums 4 and column sums n.
 * @author Gregory Morse
 */
public class A172785 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172785() {
    super(1, 3, n -> 5 * n, n -> 20, n -> 4, n -> n);
  }
}

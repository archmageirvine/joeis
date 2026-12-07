package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172709 Number of 7*n X 14 0..2 arrays with row sums 2 and column sums n.
 * @author Gregory Morse
 */
public class A172709 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172709() {
    super(1, 2, n -> 7 * n, n -> 14, n -> 2, n -> n);
  }
}

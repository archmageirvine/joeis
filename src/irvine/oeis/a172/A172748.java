package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172748 Number of n X n 0..3 arrays with row sums 2*n and column sums 2*n.
 * @author Gregory Morse
 */
public class A172748 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172748() {
    super(1, 3, n -> n, n -> n, n -> 2 * n, n -> 2 * n);
  }
}

package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172649 Number of 2*n X n 0..2 arrays with row sums 3 and column sums 6.
 * @author Gregory Morse
 */
public class A172649 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172649() {
    super(1, 2, n -> 2 * n, n -> n, n -> 3, n -> 6);
  }
}

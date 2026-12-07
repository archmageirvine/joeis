package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172588 Number of 5*n X 20 0..1 arrays with row sums 4 and column sums n.
 * @author Gregory Morse
 */
public class A172588 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172588() {
    super(1, 1, n -> 5 * n, n -> 20, n -> 4, n -> n);
  }
}

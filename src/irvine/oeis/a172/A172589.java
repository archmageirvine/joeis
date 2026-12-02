package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172589 Number of 5*n X 10 0..1 arrays with row sums 2 and column sums n.
 * @author Gregory Morse
 */
public class A172589 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172589() {
    super(1, 1, n -> 5 * n, n -> 10, n -> 2, n -> n);
  }
}

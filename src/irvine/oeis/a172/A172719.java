package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172719 Number of 9*n X 18 0..2 arrays with row sums 2 and column sums n.
 * @author Gregory Morse
 */
public class A172719 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172719() {
    super(1, 2, n -> 9 * n, n -> 18, n -> 2, n -> n);
  }
}

package irvine.oeis.a203;

import irvine.oeis.EqualMarginMatrix;
import irvine.oeis.triangle.LambdaArray;

/**
 * A203564 T(n,k) = Number of n X k 0..2 arrays with row sums equal and column sums equal.
 * @author Gregory Morse
 */
public class A203564 extends LambdaArray {

  /** Construct the sequence. */
  public A203564() {
    super(1, 1, 1, -1, (n, k) -> EqualMarginMatrix.count(n, k, 2));
  }
}

package irvine.oeis.a118;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaArray;

/**
 * A118978 Array read by antidiagonals: the n-th row contains the binomial transform of row n-1 of A014410.
 * @author Gregory Morse
 */
public class A118978 extends LambdaArray {

  /** Construct the sequence. */
  public A118978() {
    super(1, 0, 0, 1, (n, k) -> Integers.SINGLETON.sum(0, Math.min(n, k), j -> Binomial.binomial(k, j).multiply(Binomial.binomial(n + 2L, j + 1))));
  }
}

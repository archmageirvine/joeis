package irvine.oeis.a136;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A136555 Square array, read by antidiagonals, where T(n,k) = binomial(2^k + n-1, k).
 * @author Gregory Morse
 */
public class A136555 extends LambdaArray {

  /** Construct the sequence. */
  public A136555() {
    super(0, (n, k) -> Binomial.binomial(Z.ONE.shiftLeft(n).add(k - 1L), Z.valueOf(n)));
  }
}

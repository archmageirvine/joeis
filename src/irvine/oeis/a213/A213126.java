package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A213126 Rows of triangle formed using Pascal's rule, except sums in the n-th row are modulo n: T(n,0) = T(n,n) = 1 and T(n,k) = (T(n-1,k-1) + T(n-1,k)) mod n.
 * @author Gregory Morse
 */
public class A213126 extends Triangle {

  /** Construct the sequence. */
  public A213126() {
    setOffset(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    return (Z.valueOf(k).equals(Z.ZERO) || Z.valueOf(k).equals(Z.valueOf(n))) ? Z.ONE : get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()), Math.toIntExact(Z.valueOf(k).subtract(1).longValueExact())).add(get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()), Math.toIntExact(k))).mod(Z.valueOf(n));
  }
}

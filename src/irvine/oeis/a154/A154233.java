package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A154233 Triangle T(n, k) = T(n-1, k) + T(n-1, k-1) + (n^2 +n -1)*T(n-2, k-1), read by rows.
 * @author Gregory Morse
 */
public class A154233 extends Triangle {

  /** Construct the sequence. */
  public A154233() {
    setOffset(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    return (Z.valueOf(k).equals(Z.ZERO) || Z.valueOf(k).equals(Z.valueOf(n))) ? Z.ONE : get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()), Math.toIntExact(k)).add(get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()), Math.toIntExact(Z.valueOf(k).subtract(1).longValueExact()))).add(Z.valueOf(n).pow(2).add(n).subtract(1).multiply(get(Math.toIntExact(Z.valueOf(n).subtract(2).longValueExact()), Math.toIntExact(Z.valueOf(k).subtract(1).longValueExact()))));
  }
}

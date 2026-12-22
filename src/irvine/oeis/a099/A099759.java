package irvine.oeis.a099;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A099759 Triangle read by rows: T(n,0)=1, T(n,n)=1, T(n, k) = 2*(n-k)*T(n-1, k-1) + 2*k*T(n-1, k).
 * @author Gregory Morse
 */
public class A099759 extends Triangle {

  /** Construct the sequence. */
  public A099759() {
    setOffset(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    return (Z.valueOf(k).equals(Z.ZERO) || Z.valueOf(k).equals(Z.valueOf(n))) ? Z.ONE : Z.valueOf(n).subtract(k)
      .multiply(2).multiply(get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()),
      Math.toIntExact(Z.valueOf(k).subtract(1).longValueExact()))).add(Z.TWO.multiply(k)
      .multiply(get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()), Math.toIntExact(k))));
  }
}

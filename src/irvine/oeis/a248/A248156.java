package irvine.oeis.a248;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A248156 Inverse Riordan triangle of A106513: Riordan ((1 - 2*x^2 )/(1 + x), x/(1+x)).
 * @author Gregory Morse
 */
public class A248156 extends Triangle {

  /** Construct the sequence. */
  public A248156() {
    setOffset(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    return Z.valueOf(k).equals(Z.valueOf(n)) ? Z.ONE : (Z.valueOf(k).equals(Z.ZERO) ? Z.NEG_ONE.pow(n)
      .multiply(Z.THREE.subtract(n)) : get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()),
      Math.toIntExact(Z.valueOf(k).subtract(1).longValueExact()))
      .subtract(get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()), Math.toIntExact(k))));
  }
}

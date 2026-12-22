package irvine.oeis.a244;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A244419 Coefficient triangle of polynomials related to the Dirichlet kernel. Rising powers. Riordan triangle ((1+z)/(1+z^2), 2*z/(1+z^2)).
 * @author Gregory Morse
 */
public class A244419 extends Triangle {

  /** Construct the sequence. */
  public A244419() {
    setOffset(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    return Z.valueOf(k).equals(Z.ZERO) ? Z.NEG_ONE.pow(new Q(n, 2).floor()) : ((((Z.ZERO
      .compareTo(Z.valueOf(n)) <= 0) && (Z.valueOf(n)
      .compareTo(Z.valueOf(k)) < 0)) || (Z.valueOf(n).equals(Z.valueOf(-1)) && Z.valueOf(k).equals(Z.ONE))) ? Z.ZERO : get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()), Math.toIntExact(Z.valueOf(k).subtract(1).longValueExact())).multiply(2).subtract(get(Math.toIntExact(Z.valueOf(n).subtract(2).longValueExact()), Math.toIntExact(k))));
  }
}

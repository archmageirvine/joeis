package irvine.oeis.a132;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A132007 Triangle, read by rows, where T(n,k) = T(n,k-1) + n*T(n-1,k-1) for n&gt;0 and k&gt;0, with T(n,0) = T(n-1,n-1) for n&gt;0 and T(0,0) = 1.
 * @author Gregory Morse
 */
public class A132007 extends Triangle {

  /** Construct the sequence. */
  public A132007() {
    setOffset(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    return ((Z.valueOf(k).compareTo(Z.ZERO) < 0) || (Z.valueOf(n)
      .compareTo(Z.valueOf(k)) < 0)) ? Z.ZERO : ((Z.valueOf(n).equals(Z.ZERO) && Z.valueOf(k).equals(Z.ZERO)) ? Z.ONE : (Z.valueOf(k).equals(Z.ZERO) ? get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()), Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact())) : get(Math.toIntExact(n), Math.toIntExact(Z.valueOf(k).subtract(1).longValueExact())).add(get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()), Math.toIntExact(Z.valueOf(k).subtract(1).longValueExact())).multiply(n))));
  }
}

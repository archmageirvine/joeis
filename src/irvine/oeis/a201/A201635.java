package irvine.oeis.a201;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A201635 Triangle formed by T(n,n) = (-1)^n*Sum_{j=0..n} C(-n,j), T(n,k) = Sum_{j=0..k} T(n-1,j) for k=0..n-1, and n&gt;=0, read by rows.
 * @author Gregory Morse
 */
public class A201635 extends Triangle {

  /** Construct the sequence. */
  public A201635() {
    setOffset(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    return Z.valueOf(k).equals(Z.valueOf(n)) ? Z.NEG_ONE.pow(n).multiply(Integers.SINGLETON.sum(0, n,
      j -> Functions.BINOMIAL.z(Z.valueOf(n).negate(), Z.valueOf(j)))) : Integers.SINGLETON.sum(0, k,
      j -> get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()), Math.toIntExact(j)));
  }
}

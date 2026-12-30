package irvine.oeis.a152;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A152798 Triangle defined by T(n,k) = Sum_{j=0..k} C(k,j)*T(n-1,j+k) for n&gt;k&gt;0 with T(n,0)=T(n,n)=1, read by rows.
 * @author Gregory Morse
 */
public class A152798 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return k == n ? Z.ONE : Integers.SINGLETON.sum(0, Math.min(k, n - 1 - k), j -> Binomial.binomial(k, j).multiply(get(n - 1, j.intValue() + k)));
  }
}

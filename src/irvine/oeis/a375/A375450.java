package irvine.oeis.a375;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * A375450 Expansion of g.f. A(x) satisfying 0 = Sum_{k=0..n} (-1)^k * binomial(2*n-k,k) * ([x^k] A(x)^n) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A375450 extends A375440 {

  @Override
  protected Z weight(final int n, final int k) {
    return Binomial.binomial(2L * n - k, k);
  }
}

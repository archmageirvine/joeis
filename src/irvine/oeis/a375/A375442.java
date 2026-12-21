package irvine.oeis.a375;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * A375442 Expansion of g.f. A(x) satisfying 0 = Sum_{k=0..n} (-1)^k * binomial(4*n-3*k, k) * ([x^k] A(x)^n) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A375442 extends A375440 {

  @Override
  protected Z weight(final int n, final int k) {
    return Binomial.binomial(4L * n - 3L * k, k);
  }
}

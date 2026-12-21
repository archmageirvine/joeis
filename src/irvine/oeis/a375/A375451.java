package irvine.oeis.a375;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * A375451 Expansion of g.f. A(x) satisfying 0 = Sum_{k=0..n} (-1)^k * binomial(n,k)^2 * ([x^k] A(x)^n) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A375451 extends A375440 {

  @Override
  protected Z weight(final int n, final int k) {
    return Binomial.binomial(n, k).square();
  }
}

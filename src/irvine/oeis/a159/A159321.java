package irvine.oeis.a159;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.LogarithmicTriangle;

/**
 * A159321 L.g.f.: Sum_{n&gt;=1} a(n)*x^n/n = Sum_{n&gt;=1} (1 + C(2n-1,n-1)*x)^n * x^n/n.
 * @author Gregory Morse
 */
public class A159321 extends LogarithmicTriangle {

  @Override
  protected Z entry(final int k, final int j) {
    return Binomial.binomial(k, j).multiply(Binomial.binomial(2L * k - 1, k).pow(j));
  }
}

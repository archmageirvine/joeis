package irvine.oeis.a207;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.LogarithmicTriangle;

/**
 * A207138 L.g.f.: Sum_{n&gt;=1} x^n/n * Sum_{k=0..n} binomial(n^2, k*(n-k))*x^k = Sum_{n&gt;=1} a(n)*x^n/n.
 * @author Gregory Morse
 */
public class A207138 extends LogarithmicTriangle {

  @Override
  protected Z entry(final int k, final int j) {
    return Binomial.binomial((long) k * k, (long) j * (k - j));
  }
}

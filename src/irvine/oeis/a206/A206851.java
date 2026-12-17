package irvine.oeis.a206;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.LogarithmicTriangle;

/**
 * A206851 L.g.f.: Sum_{n&gt;=1} x^n/n * Sum_{k=0..n} binomial(n^2, k^2)*x^k = Sum_{n&gt;=1} a(n)*x^n/n.
 * @author Gregory Morse
 */
public class A206851 extends LogarithmicTriangle {

  @Override
  protected Z entry(final int k, final int j) {
    return Binomial.binomial((long) k * k, (long) j * j);
  }
}

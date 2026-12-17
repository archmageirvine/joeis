package irvine.oeis.a159;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.LogarithmicTriangle;

/**
 * A159309 L.g.f.: Sum_{n&gt;=1} a(n)*x^n/n = Sum_{n&gt;=1} (1 + sigma(n)*x)^n * x^n/n.
 * @author Gregory Morse
 */
public class A159309 extends LogarithmicTriangle {

  @Override
  protected Z entry(final int k, final int j) {
    return Binomial.binomial(k, j).multiply(Functions.SIGMA1.z(k).pow(j));
  }
}

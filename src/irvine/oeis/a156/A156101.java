package irvine.oeis.a156;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.LogarithmicTriangle;

/**
 * A156101 L.g.f.: A(x) = Sum_{n&gt;=1} a(n)*x^n/n = Sum_{n&gt;=1} (1 + 2^n*x)^n*x^n/n .
 * @author Gregory Morse
 */
public class A156101 extends LogarithmicTriangle {

  @Override
  protected Z entry(final int k, final int j) {
    return Binomial.binomial(k, j).shiftLeft((long) k * j);
  }
}

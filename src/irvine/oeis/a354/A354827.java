package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a349.A349629;

/**
 * A354827 Numerators of Dirichlet inverse of fraction A003961(n) / sigma(n).
 * @author Gregory Morse
 */
public class A354827 extends A349629 {

  A354827(final boolean denominator) {
    super(denominator);
  }

  /** Construct the sequence. */
  public A354827() {
    this(false);
  }

  @Override
  protected Q inverse(final Z p, final int e) {
    // Invert the local series, restoring the completely multiplicative numerator at the end.
    final Q[] b = new Q[e + 1];
    b[0] = Q.ONE;
    for (int k = 1; k <= e; ++k) {
      Q sum = Q.ZERO;
      Z sigma = Z.ONE;
      for (int i = 1; i <= k; ++i) {
        sigma = sigma.multiply(p).add(1);
        sum = sum.add(b[k - i].divide(sigma));
      }
      b[k] = sum.negate();
    }
    return b[e].multiply(Functions.NEXT_PRIME.z(p).pow(e));
  }
}

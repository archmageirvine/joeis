package irvine.oeis.a199;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A199248 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} [Sum_{k=0..2*n} A027907(n,k)^2 * x^k * A(x)^k]* x^n/n ), where A027907 is the triangle of trinomial coefficients.
 * A027907 is the triangle of trinomial coefficients.
 * @author Gregory Morse
 */
public class A199248 extends LambdaSequence {

  /** Construct the sequence. */
  public A199248() {
    super(0, A199248::coefficient);
  }

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  private static Z coefficient(final long n) {
    final int size = Math.toIntExact(n);
    final Z[] g = new Z[size + 1];
    for (int k = 0; k <= size; ++k) {
      // G(x) = (1-x^5)/(1-x) + x^3/(1-x)^2.
      g[k] = Z.valueOf((k < 5 ? 1 : 0) + Math.max(0, k - 2));
    }
    // Lagrange inversion for A(x) = G(x*A(x)).
    return RING.pow(Polynomial.create(g), n + 1, size).coeff(size).divide(n + 1);
  }
}

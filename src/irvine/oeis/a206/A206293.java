package irvine.oeis.a206;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;

/**
 * A206293 G.f. satisfies: A(x) = Sum_{n&gt;=0} Product_{k=1..n} Series_Reversion( x/A(x^k) ).
 * @author Gregory Morse
 */
public class A206293 extends MemorySequence {

  /** Construct the sequence. */
  public A206293() {
    super();
  }

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  @Override
  protected Z computeNext() {
    final int n = size();
    if (n == 0) {
      return Z.ONE;
    }
    final Polynomial<Z> b = polynomial();
    Polynomial<Z> product = RING.one();
    Z total = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      final int degree = n - k;
      final Z[] coefficients = new Z[degree / k + 1];
      coefficients[0] = Z.ONE;
      for (int j = 1; j < coefficients.length; ++j) {
        // Lagrange inversion for G_k = x*B(G_k^k).
        final int exponent = k * j + 1;
        coefficients[j] = RING.pow(b, exponent, j).coeff(j).divide(exponent);
      }
      product = RING.multiply(product, Polynomial.create(coefficients).substitutePower(k, degree), degree);
      total = total.add(product.coeff(degree));
    }
    return total;
  }
}

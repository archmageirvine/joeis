package irvine.oeis.a206;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A206293 G.f. satisfies: A(x) = Sum_{n&gt;=0} Product_{k=1..n} Series_Reversion( x/A(x^k) ).
 * @author Gregory Morse
 */
public class A206293 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  private final Polynomial<Z> mB = RING.empty();

  @Override
  public Z next() {
    final int n = mB.size();
    if (n == 0) {
      mB.add(Z.ONE);
      return Z.ONE;
    }
    Polynomial<Z> product = RING.one();
    Z total = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      final int degree = n - k;
      final Z[] coefficients = new Z[degree / k + 1];
      coefficients[0] = Z.ONE;
      for (int j = 1; j < coefficients.length; ++j) {
        // Lagrange inversion for G_k = x*B(G_k^k).
        final int exponent = k * j + 1;
        coefficients[j] = RING.pow(mB, exponent, j).coeff(j).divide(exponent);
      }
      product = RING.multiply(product, Polynomial.create(coefficients).substitutePower(k, degree), degree);
      total = total.add(product.coeff(degree));
    }
    mB.add(total);
    return total;
  }
}

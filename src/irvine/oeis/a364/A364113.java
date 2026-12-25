package irvine.oeis.a364;

import irvine.math.MemoryFunctionInt2;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A364113 Square array read by ascending antidiagonals: T(n,k) = [x^k] 1/(1 - x) * Legendre_P(k, (1 + x)/(1 - x))^n for n, k &gt;= 0.
 * @author Gregory Morse
 */
public class A364113 extends AntidiagonalSequence {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  /** Construct the sequence. */
  public A364113() {
    super(new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int k, final int n) {
        final Polynomial<Z> p = RING.empty();
        for (int j = 0; j <= k; ++j) {
          p.add(Binomial.binomial(k, j).square());
        }
        final Polynomial<Z> power = RING.pow(p, n, k);
        Z sum = Z.ZERO;
        for (int j = 0; j <= k; ++j) {
          sum = sum.add(power.coeff(j).multiply(Binomial.binomial((long) n * k + k - j, k - j)));
        }
        return sum;
      }
    });
  }
}

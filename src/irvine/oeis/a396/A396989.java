package irvine.oeis.a396;

import irvine.math.MemoryFunctionInt2;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A396989 Number of labeled trees on n vertices in which the number of vertices of degree 1 equals the graph diameter.
 * @author Sean A. Irvine
 */
public class A396989 extends Sequence2 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private int mN = 1;

  // Forests of rooted trees of height at most h, marked by number of leaves.
  private final MemoryFunctionInt2<Polynomial<Z>> mForests = new MemoryFunctionInt2<>() {
    @Override
    protected Polynomial<Z> compute(final int h, final int n) {
      if (n == 0) {
        return RING.one();
      }
      Polynomial<Z> sum = RING.zero();
      for (int j = 1; j <= n; ++j) {
        final Polynomial<Z> p = RING.multiply(tree(h, j), get(h, n - j));
        sum = RING.add(sum, RING.multiply(p, Binomial.binomial(n - 1, j - 1)));
      }
      return sum;
    }
  };

  private Polynomial<Z> forest(final int h, final int n) {
    return h < 0 && n > 0 ? RING.zero() : mForests.get(Math.max(0, h), n);
  }

  private Polynomial<Z> tree(final int h, final int n) {
    if (h < 0) {
      return RING.zero();
    }
    return n == 1 ? RING.x() : RING.multiply(forest(h - 1, n - 1), Z.valueOf(n));
  }

  private Polynomial<Z> exact(final int h, final int n) {
    return RING.subtract(tree(h, n), tree(h - 1, n));
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int d = 1; d < mN; ++d) {
      final int h = (d - 1) / 2;
      if ((d & 1) != 0) {
        // Central edge: two unordered trees of exact height h.
        Z pairs = Z.ZERO;
        for (int j = 1; j < mN; ++j) {
          pairs = pairs.add(RING.multiply(exact(h, j), exact(h, mN - j)).coeff(d).multiply(Binomial.binomial(mN, j)));
        }
        sum = sum.add(pairs.divide2());
      } else {
        // Central vertex: at least two branches must reach height h.
        Z count = forest(h, mN - 1).coeff(d).subtract(forest(h - 1, mN - 1).coeff(d));
        for (int j = 1; j < mN; ++j) {
          final Polynomial<Z> one = RING.multiply(exact(h, j), forest(h - 1, mN - 1 - j));
          count = count.subtract(one.coeff(d).multiply(Binomial.binomial(mN - 1, j)));
        }
        sum = sum.add(count.multiply(mN));
      }
    }
    return sum;
  }
}

package irvine.oeis.a145;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunction2Sequence;

/**
 * A145074 Coefficient of x^(4^n) in Q(x)^(n+1) where Q(x) = Sum_{k&gt;=0} (x^(4^k) + x^(2*4^k) + x^(3*4^k)).
 * @author Sean A. Irvine
 */
public class A145074 extends MemoryFunction2Sequence<Z, Z> {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private static final Polynomial<Z> LOW = Polynomial.create(0, 1, 1, 1);
  private int mN = -1;

  @Override
  protected Z compute(final Z n, final Z k) {
    if (k.isZero()) {
      return n.isZero() ? Z.ONE : Z.ZERO;
    }
    if (n.compareTo(k) < 0) {
      return Z.ZERO;
    }
    // [x^n] Q(x)^k, using Q(x) = x + x^2 + x^3 + Q(x^4).
    Z sum = Z.ZERO;
    Polynomial<Z> p = RING.one();
    final int m = k.intValueExact();
    for (int j = 0; j <= m; ++j) {
      if (j > 0) {
        p = RING.multiply(p, LOW);
      }
      Z s = Z.ZERO;
      for (int r = (int) n.mod(4); r <= p.degree(); r += 4) {
        if (r >= j && n.compareTo(Z.valueOf(r)) >= 0) {
          s = s.add(p.coeff(r).multiply(get(n.subtract(r).shiftRight(2), k.subtract(j))));
        }
      }
      sum = sum.add(Binomial.binomial(m, j).multiply(s));
    }
    return sum;
  }

  @Override
  public Z next() {
    return get(Z.ONE.shiftLeft(2 * ++mN), Z.valueOf(mN + 1));
  }
}

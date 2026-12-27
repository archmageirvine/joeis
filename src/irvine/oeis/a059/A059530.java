package irvine.oeis.a059;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence3;

/**
 * A059530 Triangle T(n,k) of k-block T_0-tricoverings of an n-set, n &gt;= 3, k = 0..2*n.
 * @author Sean A. Irvine
 */
public class A059530 extends Sequence3 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private int mN = 2;
  private int mM = 4;
  private Polynomial<Polynomial<Q>> mEgf = null;

  protected Polynomial<Polynomial<Q>> get(final int n, final int m) {
    // Use exponential coefficients in x to keep the arithmetic integral.
    final List<Polynomial<Z>> base = new ArrayList<>();
    final List<Polynomial<Z>> correction = new ArrayList<>();
    final Polynomial<Polynomial<Q>> result = new Polynomial<>("x", Polynomial.create(Q.ZERO), Polynomial.create(Q.ONE));
    for (int i = 0; i <= m; ++i) {
      // [x^i/i!] Sum x^k/k! (1+y)^C(k,3) exp(-x^2 (1+y)^k/2).
      Polynomial<Z> p = RING.zero();
      Z weight = Z.ONE;
      for (int k = i; k >= 0; k -= 2) {
        if (k <= 2 * n) {
          final long power = Binomial.binomial(k, 3).longValueExact() + (long) k * (i - k) / 2;
          p = RING.add(p, RING.multiply(RING.pow(RING.onePlusXToTheN(1), power, n + 1), weight));
        }
        weight = weight.multiply(-k).multiply(k - 1).divide(i - k + 2);
      }
      base.add(p);
      // Differentiate exp(-x + x^2/2 + y*x^3/3).
      Polynomial<Z> c = i == 0 ? RING.one() : RING.negate(correction.get(i - 1));
      if (i >= 2) {
        c = RING.add(c, RING.multiply(correction.get(i - 2), Z.valueOf(i - 1)));
      }
      if (i >= 3) {
        c = RING.add(c, RING.multiply(correction.get(i - 3).shift(1), Z.valueOf((long) (i - 1) * (i - 2))));
      }
      correction.add(c);
      Polynomial<Z> coeff = RING.zero();
      for (int j = 0; j <= i; ++j) {
        coeff = RING.add(coeff, RING.multiply(RING.multiply(base.get(j), correction.get(i - j), n + 1), Binomial.binomial(i, j)));
      }
      final Z f = Functions.FACTORIAL.z(i);
      final Polynomial<Q> row = new Polynomial<>("y", Q.ZERO, Q.ONE);
      for (final Z z : coeff) {
        row.add(new Q(z, f));
      }
      result.add(row);
    }
    return result;
  }

  @Override
  public Z next() {
    if (++mM > 2 * mN) {
      ++mN;
      mM = 0;
      mEgf = get(mN, 2 * mN);
    }
    return mEgf.coeff(mM).coeff(mN).multiply(Functions.FACTORIAL.z(mN)).toZ();
  }
}

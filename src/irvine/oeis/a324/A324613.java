package irvine.oeis.a324;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A324613 G.f. A(x) satisfies: 1 + 4*x = Sum_{n&gt;=0} (4^n + q*A(x))^n * x^n / (1 + 4^n*q*x*A(x))^(n+1), where q = sqrt(128/3).
 * @author Gregory Morse
 */
public class A324613 extends ImplicitSeriesSum {

  // At degree m in the explicit x, pair j with r-j in the
  // coefficient of (q*A)^r. Odd r cancel. At m=2 this gives
  // 256*(1-A^2), so solve for A^2 after dividing by 256*x^2.
  private static Series<Q> term(final long m, final Series<Q> a) {
    Series<Q> sum = SQ.zero();
    Q scale = new Q(1, 256);
    for (long r = 0; r <= m; r += 2) {
      Z c = Z.ZERO;
      for (long j = 0; j <= r; ++j) {
        final Z t = Binomial.binomial(r, j).shiftLeft(2 * (m - j) * (m - r + j));
        c = (j & 1) == 0 ? c.add(t) : c.subtract(t);
      }
      sum = SQ.add(sum, SQ.multiply(SQ.pow(a, r), scale.multiply(c).multiply(Binomial.binomial(m, r))));
      scale = scale.multiply(new Q(128, 3));
    }
    return sum;
  }

  /** Construct the sequence. */
  public A324613() {
    super(2, false, Q::new, (k, a) -> term(k + 2, a));
  }
}

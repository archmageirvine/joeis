package irvine.oeis.a196;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.z.Binomial;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A196022 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} 1/n! * Sum_{k=0..n} C(n,k)*(1 + x/2*A(x)^(n-k))^(n-k) * (-1 + x/2*A(x)^k)^k.
 * @author Gregory Morse
 */
public class A196022 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A196022() {
    super(1, true, Q::new, (n, a) -> {
      // Expand both binomials and sum the two remaining exponential series.
      Series<Q> sum = SQ.zero();
      for (long j = 0; j <= n; ++j) {
        final long k = n - j;
        final Series<Q> e = RationalSeriesEnum.EXP.s(SQ.subtract(SQ.pow(a, j), SQ.pow(a, k)));
        final Series<Q> g = SQ.multiply(SQ.pow(a, j * j + k * k), e);
        sum = SQ.add(sum, SQ.multiply(g, new Q(Binomial.binomial(n, j))));
      }
      return SQ.divide(sum, new Q(Functions.FACTORIAL.z(n).shiftLeft(n)));
    });
  }
}

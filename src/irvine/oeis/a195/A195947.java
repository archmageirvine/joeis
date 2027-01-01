package irvine.oeis.a195;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A195947 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} (-1)^n/n! * Sum_{k=0..n} (-1)^k*C(n,k)*(1 + x*A(x)^k)^k.
 * @author Gregory Morse
 */
public class A195947 extends ImplicitSeriesSum {

  protected A195947(final int scale) {
    // Collect equal powers of x in the binomial sum before expanding A.
    super(1, true, Q::new, (k, a) -> {
      final Series<Q> g = scale < 0 ? SQ.inverse(SQ.pow(a, k)) : SQ.pow(a, scale * k);
      final Series<Q> h = RationalSeriesEnum.EXP.s(SQ.subtract(g, SQ.one()));
      return SQ.divide(SQ.multiply(SQ.pow(g, k), h), new Q(Functions.FACTORIAL.z(k)));
    });
  }

  /** Construct the sequence. */
  public A195947() {
    this(1);
  }
}

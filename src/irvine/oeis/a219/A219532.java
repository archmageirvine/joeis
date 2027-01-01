package irvine.oeis.a219;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A219532 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} n^n*(n+1)^(n-1) * exp(-n*(n+1)*x/A(x)) * (x/A(x))^n / n!.
 * @author Gregory Morse
 */
public class A219532 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A219532() {
    super(1, false, Q::new, (k, a) -> {
      final Series<Q> f = SQ.inverse(a);
      final Series<Q> e = RationalSeriesEnum.EXP.s(SQ.shift(SQ.multiply(f, new Q(-k * (k + 1))), 1));
      final Z c = Z.valueOf(k).pow(k).multiply(Z.valueOf(k + 1).pow(k - 1));
      return SQ.multiply(SQ.multiply(SQ.pow(f, k), e), new Q(c, Functions.FACTORIAL.z(k)));
    });
  }
}

package irvine.oeis.a185;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.GfSequence;
import irvine.oeis.gf.WeightedExcursionSeries;

/**
 * A185618 G.f.: A(x) = 1/(1 - x/((1-x) - x/((1-x)^2 - x/((1-x)^3 -...)))), a continued fraction.
 * @author Gregory Morse
 */
public class A185618 extends GfSequence {

  /** Construct the sequence. */
  public A185618() {
    super(0, Series.toQ(new WeightedExcursionSeries(k -> Polynomial.create(1).shift(1),
      A185618::level, false)));
  }

  private static Polynomial<Z> level(final int h) {
    final Polynomial<Z> result = Polynomial.create(0);
    for (int k = 1; k <= h; ++k) {
      result.add(Binomial.binomial(h, k).multiply((k & 1) == 1 ? 1 : -1));
    }
    return result;
  }
}

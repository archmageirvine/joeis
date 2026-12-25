package irvine.oeis.a292;

import irvine.math.function.Functions;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;
import irvine.oeis.gf.WeightedExcursionSeries;

/**
 * A292801 Expansion of 1/(1 + x^2 + x^3/(1 + x^5 + x^7/(1 + x^11 + x^13/(1 + ... + x^prime(2*k)/(1 + x^prime(2*k+1) + ...))))), a continued fraction.
 * @author Gregory Morse
 */
public class A292801 extends GfSequence {

  /** Construct the sequence. */
  public A292801() {
    super(0, Series.toQ(new WeightedExcursionSeries(k -> Polynomial.create(-1).shift(Functions.PRIME.i(2L * k)),
      h -> WeightedExcursionSeries.monomial(-1, Functions.PRIME.i(2L * h + 1)), false)));
  }
}

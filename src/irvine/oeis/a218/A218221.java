package irvine.oeis.a218;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.math.z.Binomial;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A218221 G.f.: 1/(1-x/(1-4*x/(1-10*x/(1-20*x/(1-35*x/(1-56*x/(1-...))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A218221 extends GfSequence {

  /** Construct the sequence. */
  public A218221() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> 1, k -> Polynomial.create(Binomial.binomial(k + 2L, 3)), k -> 0)));
  }
}

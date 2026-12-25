package irvine.oeis.a257;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;
import irvine.oeis.gf.WeightedExcursionSeries;

/**
 * A257544 Expansion of e.g.f. 1/(1 - x/(1 - (x^2/2!)/(1 - (x^3/3!)/(1 - (x^4/4!)/(1 - (x^5/5!)/(1 -... (x^n/n!)/(1 -...))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A257544 extends GfSequence {

  /** Construct the sequence. */
  public A257544() {
    super(0, Series.toQ(new WeightedExcursionSeries(k -> Polynomial.create(1).shift(k),
      h -> Polynomial.create(0), true)));
  }
}

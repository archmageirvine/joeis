package irvine.oeis.a088;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;
import irvine.oeis.gf.WeightedExcursionSeries;

/**
 * A088353 G.f. = continued fraction: A(x)=1/(1-x-x^2-x^3/(1-x^4-x^5-x^6/(1-x^7-x^8-x^9/(...)))).
 * @author Gregory Morse
 */
public class A088353 extends GfSequence {

  /** Construct the sequence. */
  public A088353() {
    super(0, Series.toQ(new WeightedExcursionSeries(k -> Polynomial.create(1).shift(3 * k),
      h -> Polynomial.create(1, 1).shift(3 * h + 1), false)));
  }
}

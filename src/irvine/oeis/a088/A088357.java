package irvine.oeis.a088;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A088357 G.f. = continued fraction: A(x)=1/(1-x/(1-2*x^2/(1-3*x^3/(1-4*x^4/(...))))).
 * @author Gregory Morse
 */
public class A088357 extends GfSequence {

  /** Construct the sequence. */
  public A088357() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> k, k -> Polynomial.create(k), k -> 0)));
  }
}

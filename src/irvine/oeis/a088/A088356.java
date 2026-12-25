package irvine.oeis.a088;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A088356 G.f. = continued fraction: A(x)=1/(1-x^2-x/(1-x^2-x^2/(1-x^2-x^3/(1-x^2-x^4/(...))))).
 * @author Gregory Morse
 */
public class A088356 extends GfSequence {

  /** Construct the sequence. */
  public A088356() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> k, k -> Polynomial.create(1), k -> 2)));
  }
}

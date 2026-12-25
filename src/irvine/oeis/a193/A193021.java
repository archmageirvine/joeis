package irvine.oeis.a193;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A193021 G.f.: A(x) = 1/(1 - x*(1+x)/(1 - x^2*(1+x)/(1 - x^3*(1+x)/(1 - x^4*(1+x)/(1 - ...))))), a continued fraction.
 * @author Gregory Morse
 */
public class A193021 extends GfSequence {

  /** Construct the sequence. */
  public A193021() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> k, k -> Polynomial.create(1, 1), k -> 0)));
  }
}

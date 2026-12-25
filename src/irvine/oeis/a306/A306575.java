package irvine.oeis.a306;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A306575 Expansion of 1/(1 - x - x^2/(1 - x^2 - x^3/(1 - x^3 - x^4/(1 - x^4 - x^5/(1 - ...))))), a continued fraction.
 * @author Gregory Morse
 */
public class A306575 extends GfSequence {

  /** Construct the sequence. */
  public A306575() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> k + 1, k -> Polynomial.create(1), k -> k + 1)));
  }
}

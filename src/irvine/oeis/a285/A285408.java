package irvine.oeis.a285;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A285408 Expansion of 1/(1 + x/(1 + x^4/(1 + x^9/(1 + x^16/(1 + x^25/(1 + ... + x^(k^2)/(1 + ...))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A285408 extends GfSequence {

  /** Construct the sequence. */
  public A285408() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> Math.multiplyExact(k, k), k -> Polynomial.create(-1), k -> 0)));
  }
}

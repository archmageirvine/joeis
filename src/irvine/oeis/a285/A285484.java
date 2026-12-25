package irvine.oeis.a285;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A285484 G.f.: 1/(1 + x/(1 + x^3/(1 + x^6/(1 + x^10/(1 + x^15/(1 + ... + x^(k*(k+1)/2)/(1 + ...))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A285484 extends GfSequence {

  /** Construct the sequence. */
  public A285484() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> Math.toIntExact((long) k * (k + 1) / 2), k -> Polynomial.create(-1), k -> 0)));
  }
}

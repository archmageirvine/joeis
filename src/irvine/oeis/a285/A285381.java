package irvine.oeis.a285;

import irvine.math.function.Functions;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A285381 G.f.: 1/(1 - 1!*x/(1 - 2!*x^2/(1 - 3!*x^3/(1 - 4!*x^4/(1 - 5!*x^5/(1 - 6!*x^6/(1 - ...))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A285381 extends GfSequence {

  /** Construct the sequence. */
  public A285381() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> k, k -> Polynomial.create(Functions.FACTORIAL.z(k)), k -> 0)));
  }
}

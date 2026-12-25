package irvine.oeis.a285;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A285407 G.f.: 1/(1 - x^2/(1 - x^3/(1 - x^5/(1 - x^7/(1 - x^11/(1 - ... - x^prime(k)/(1 - ... ))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A285407 extends GfSequence {

  /** Construct the sequence. */
  public A285407() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> Functions.PRIME.i(k))));
  }
}

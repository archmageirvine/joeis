package irvine.oeis.a347;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.math.z.Z;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.EgfSequence;

/**
 * A347795 Expansion of e.g.f. 1/(1 - x*exp(x)/(1 - 4*x*exp(x)/(1 - 9*x*exp(x)/(1 - 16*x*exp(x)/(1 - ...))))), a continued fraction.
 * @author Gregory Morse
 */
public class A347795 extends EgfSequence {

  /** Construct the sequence. */
  public A347795() {
    super(0, SQ.substitute(Series.toQ(new ContinuedFractionSeries(k -> 1, k -> Polynomial.create(Z.valueOf(k).square()), k -> 0)), SeriesParser.parse("x*exp(x)")));
  }
}

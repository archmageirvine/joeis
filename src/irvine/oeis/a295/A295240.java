package irvine.oeis.a295;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.EgfSequence;

/**
 * A295240 Expansion of e.g.f. 1/(1 - x*exp(x)/(1 - 2*x*exp(x)/(1 - 3*x*exp(x)/(1 - 4*x*exp(x)/(1 - ...))))), a continued fraction.
 * @author Gregory Morse
 */
public class A295240 extends EgfSequence {

  /** Construct the sequence. */
  public A295240() {
    super(0, SQ.substitute(Series.toQ(new ContinuedFractionSeries(k -> 1, k -> Polynomial.create(k), k -> 0)), SeriesParser.parse("x*exp(x)")));
  }
}

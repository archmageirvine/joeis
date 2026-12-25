package irvine.oeis.a193;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A193550 O.g.f.: 1/(1 - x/(1 - x/(1 - 9*x/(1 - 9*x/(1 - 25*x/(1 - 25*x/(1 - 49*x/(1 - 49*x/(1-...))))))))), a continued fraction involving the odd squares.
 * @author Gregory Morse
 */
public class A193550 extends GfSequence {

  /** Construct the sequence. */
  public A193550() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> 1, k -> Polynomial.create(Z.valueOf(2L * ((k - 1) / 2) + 1).square()), k -> 0)));
  }
}

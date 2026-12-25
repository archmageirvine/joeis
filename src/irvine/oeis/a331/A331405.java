package irvine.oeis.a331;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A331405 G.f.: 1/(1 - 1*2*x/(1 + 2*3*x/(1 - 3*4*x/(1 + 4*5*x/(1 - 5*6*x/(1 + ...)))))), a continued fraction.
 * @author Gregory Morse
 */
public class A331405 extends GfSequence {

  /** Construct the sequence. */
  public A331405() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> 1, k -> Polynomial.create(Z.valueOf(k).multiply(k + 1L).multiply((k & 1) == 0 ? -1 : 1)), k -> 0)));
  }
}

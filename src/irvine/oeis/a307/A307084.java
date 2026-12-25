package irvine.oeis.a307;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A307084 Expansion of 1/(1 - 1^1*x/(1 - 2^2*x/(1 - 3^3*x/(1 - 4^4*x/(1 - 5^5*x/(1 - ...)))))), a continued fraction.
 * @author Gregory Morse
 */
public class A307084 extends GfSequence {

  /** Construct the sequence. */
  public A307084() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> 1, k -> Polynomial.create(Z.valueOf(k).pow(k)), k -> 0)));
  }
}

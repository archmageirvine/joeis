package irvine.oeis.a400;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A400574 Expansion of 1/(1 + 1^2*x/(1 + 3*2^2*x/(1 + 3^2*x/(1 + 3*4^2*x/(1 + 5^2*x/(1 + 3*6^2*x/(1 + 7^2*x/(1 + ...)))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A400574 extends GfSequence {

  /** Construct the sequence. */
  public A400574() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> 1, k -> Polynomial.create(Z.valueOf(k).square().multiply((k & 1) == 0 ? -3 : -1)), k -> 0)));
  }
}

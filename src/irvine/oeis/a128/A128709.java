package irvine.oeis.a128;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A128709 O.g.f.: A(x) = 1/(1-1*x/(1-3*x/(1-5*x/(1-7*x/(1-...-(2n-1)*x/(1-...)))))) (continued fraction).
 * @author Gregory Morse
 */
public class A128709 extends GfSequence {

  /** Construct the sequence. */
  public A128709() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> 1, k -> Polynomial.create(2L * k - 1), k -> 0)));
  }
}

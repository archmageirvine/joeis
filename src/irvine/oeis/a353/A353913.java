package irvine.oeis.a353;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.SeriesRing;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A353913 Product_{n&gt;=1} 1 / (1 - a(n)*x^n/n!) = 1 + arcsin(x).
 * @author Gregory Morse
 */
public class A353913 extends InversePowerProduct {

  /** Construct the sequence. */
  public A353913() {
    super(SeriesRing.SQ.add(SeriesRing.SQ.one(), RationalSeriesEnum.ASIN.s()), true, InversePowerProduct::egf);
  }
}

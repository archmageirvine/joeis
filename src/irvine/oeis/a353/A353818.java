package irvine.oeis.a353;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.SeriesRing;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A353818 Product_{n&gt;=1} (1 + a(n)*x^n/n!) = 1 + arcsin(x).
 * @author Gregory Morse
 */
public class A353818 extends InversePowerProduct {

  /** Construct the sequence. */
  public A353818() {
    super(SeriesRing.SQ.add(SeriesRing.SQ.one(), RationalSeriesEnum.ASIN.s()), false, InversePowerProduct::egf);
  }
}

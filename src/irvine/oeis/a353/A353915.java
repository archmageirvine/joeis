package irvine.oeis.a353;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.SeriesRing;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A353915 Product_{n&gt;=1} 1 / (1 - a(n)*x^n/n!) = 1 + arctan(x).
 * @author Gregory Morse
 */
public class A353915 extends InversePowerProduct {

  /** Construct the sequence. */
  public A353915() {
    super(SeriesRing.SQ.add(SeriesRing.SQ.one(), RationalSeriesEnum.ATAN.s()), true, InversePowerProduct::egf);
  }
}

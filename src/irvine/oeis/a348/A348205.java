package irvine.oeis.a348;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.SeriesRing;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A348205 Product_{n&gt;=1} 1 / (1 - a(n)*x^n/n!) = 1 + log(1 + x).
 * @author Gregory Morse
 */
public class A348205 extends InversePowerProduct {

  /** Construct the sequence. */
  public A348205() {
    super(SeriesRing.SQ.add(SeriesRing.SQ.one(), RationalSeriesEnum.LOG1P.s()), true, InversePowerProduct::egf);
  }
}

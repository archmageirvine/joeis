package irvine.oeis.a348;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.SeriesRing;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A348206 Product_{n&gt;=1} (1 + a(n)*x^n/n!) = 1 + log(1 + x).
 * @author Gregory Morse
 */
public class A348206 extends InversePowerProduct {

  /** Construct the sequence. */
  public A348206() {
    super(SeriesRing.SQ.add(SeriesRing.SQ.one(), RationalSeriesEnum.LOG1P.s()), false, InversePowerProduct::egf);
  }
}

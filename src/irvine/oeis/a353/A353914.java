package irvine.oeis.a353;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.SeriesRing;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A353914 Product_{n&gt;=1} 1 / (1 - a(n)*x^n/n!) = 1 + arcsinh(x).
 * @author Gregory Morse
 */
public class A353914 extends InversePowerProduct {

  /** Construct the sequence. */
  public A353914() {
    super(SeriesRing.SQ.add(SeriesRing.SQ.one(), RationalSeriesEnum.ASINH.s()), true, InversePowerProduct::egf);
  }
}

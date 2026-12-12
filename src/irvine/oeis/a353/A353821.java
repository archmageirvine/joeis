package irvine.oeis.a353;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.SeriesRing;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A353821 Product_{n&gt;=1} (1 + a(n)*x^n/n!) = 1 + arctanh(x).
 * @author Gregory Morse
 */
public class A353821 extends InversePowerProduct {

  /** Construct the sequence. */
  public A353821() {
    super(SeriesRing.SQ.add(SeriesRing.SQ.one(), RationalSeriesEnum.ATANH.s()), false, InversePowerProduct::egf);
  }
}

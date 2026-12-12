package irvine.oeis.a353;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.SeriesRing;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A353584 Denominators of coefficients c(n) in product expansion of 1 + tan x = Product_{k&gt;=1} 1 + c(k)*x^k.
 * @author Gregory Morse
 */
public class A353584 extends InversePowerProduct {

  /** Construct the sequence. */
  public A353584() {
    super(SeriesRing.SQ.add(SeriesRing.SQ.one(), RationalSeriesEnum.TAN.s()), false, (n, q) -> q.den());
  }
}

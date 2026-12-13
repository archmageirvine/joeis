package irvine.oeis.a157;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.SeriesRing;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A157164 1/product(1 - a(n)*(x^n)/n!, n=1..infinity) = 1 + sum((x^k)/k, k=1..infinity) = 1 - log(1-x).
 * @author Gregory Morse
 */
public class A157164 extends InversePowerProduct {

  /** Construct the sequence. */
  public A157164() {
    super(SeriesRing.SQ.subtract(SeriesRing.SQ.one(), RationalSeriesEnum.LOG1P.s(SeriesRing.SQ.negate(SeriesRing.SQ.x()))), true, InversePowerProduct::egf);
  }
}

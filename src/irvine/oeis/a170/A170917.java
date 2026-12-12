package irvine.oeis.a170;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.SeriesRing;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A170917 Write sin(x)/x = Product_{n&gt;=1} (1 + g_n*x^(2*n)); a(n) = denominator(g_n).
 * @author Gregory Morse
 */
public class A170917 extends InversePowerProduct {

  /** Construct the sequence. */
  public A170917() {
    super(even(SeriesRing.SQ.shift(RationalSeriesEnum.SIN.s(), -1)), false, (n, q) -> q.den());
  }
}

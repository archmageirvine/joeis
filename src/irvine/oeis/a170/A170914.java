package irvine.oeis.a170;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.SeriesRing;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A170914 Write 1 + sin x = Product_{n&gt;=1} (1 + g_n * x^n); a(n) = numerator(g_n).
 * @author Gregory Morse
 */
public class A170914 extends InversePowerProduct {

  /** Construct the sequence. */
  public A170914() {
    super(SeriesRing.SQ.add(SeriesRing.SQ.one(), RationalSeriesEnum.SIN.s()), false, (n, q) -> q.num());
  }
}

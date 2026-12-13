package irvine.oeis.a328;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.SeriesRing;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A328186 Write 1/(1 + sin x) = Product_{n&gt;=1} (1 + f_n x^n); a(n) = denominator(f_n).
 * @author Gregory Morse
 */
public class A328186 extends InversePowerProduct {

  /** Construct the sequence. */
  public A328186() {
    super(SeriesRing.SQ.divide(SeriesRing.SQ.one(), SeriesRing.SQ.add(SeriesRing.SQ.one(), RationalSeriesEnum.SIN.s())), false, (n, q) -> q.den());
  }
}

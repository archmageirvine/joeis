package irvine.oeis.a170;

import irvine.math.series.RationalSeriesEnum;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A170921 Write x*cot(x) = Product_{n&gt;=1} (1 + g_n*x^(2*n)); a(n) = denominator(g_n).
 * @author Gregory Morse
 */
public class A170921 extends InversePowerProduct {

  /** Construct the sequence. */
  public A170921() {
    super(even(RationalSeriesEnum.XCOT.s()), false, (n, q) -> q.den());
  }
}

package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.oeis.BinomialProductPeaks;

/**
 * A369765 Maximal coefficient of (1 + x) * (1 + x^2) * (1 + x^3) * (1 + x^5) * ... * (1 + x^prime(n-1)).
 * @author Gregory Morse
 */
public class A369765 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A369765() {
    super(1, k -> k == 1 ? 1 : Functions.PRIME.i(k - 1), k -> 1, (k, n) -> 1,
      true, false, Statistic.MAX);
  }
}

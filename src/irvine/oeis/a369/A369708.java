package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.oeis.BinomialProductPeaks;

/**
 * A369708 Maximal coefficient of (1 + x^3) * (1 + x^5) * (1 + x^7) * ... * (1 + x^prime(n)).
 * @author Gregory Morse
 */
public class A369708 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A369708() {
    super(2, k -> Functions.PRIME.i(k), k -> 1, (k, n) -> 1,
      true, false, Statistic.MAX);
  }
}

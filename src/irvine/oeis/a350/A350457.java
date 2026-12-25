package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.oeis.BinomialProductPeaks;

/**
 * A350457 Maximal coefficient of (1 + x^2) * (1 + x^3) * (1 + x^5) * ... * (1 + x^prime(n)).
 * @author Gregory Morse
 */
public class A350457 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A350457() {
    super(1, k -> Functions.PRIME.i(k), k -> 1, (k, n) -> 1,
      true, false, Statistic.MAX);
  }
}

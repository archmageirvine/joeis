package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.oeis.BinomialProductPeaks;

/**
 * A350514 Maximal coefficient of Product_{j=1..n} (1 - x^prime(j)).
 * @author Gregory Morse
 */
public class A350514 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A350514() {
    super(1, k -> Functions.PRIME.i(k), k -> -1, (k, n) -> 1,
      true, false, Statistic.MAX);
  }
}

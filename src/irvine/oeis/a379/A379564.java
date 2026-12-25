package irvine.oeis.a379;

import irvine.math.function.Functions;
import irvine.oeis.BinomialProductPeaks;

/**
 * A379564 Largest degree of x with the largest coefficient in Product_{k=1..n} (1 + x^prime(k)).
 * @author Gregory Morse
 */
public class A379564 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A379564() {
    super(1, k -> Functions.PRIME.i(k), k -> 1, (k, n) -> 1,
      true, false, Statistic.LAST);
  }
}

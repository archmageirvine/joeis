package irvine.oeis.a379;

import irvine.math.function.Functions;
import irvine.oeis.BinomialProductPeaks;

/**
 * A379563 Smallest degree of x with the largest coefficient in Product_{k=1..n} (1 + x^prime(k)).
 * @author Gregory Morse
 */
public class A379563 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A379563() {
    super(1, k -> Functions.PRIME.i(k), k -> 1, (k, n) -> 1,
      true, false, Statistic.FIRST);
  }
}

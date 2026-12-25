package irvine.oeis.a350;

import irvine.oeis.BinomialProductPeaks;

/**
 * A350393 Smallest degree of x with the largest coefficient in Product_{k=1..n} (1 + x^k).
 * @author Gregory Morse
 */
public class A350393 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A350393() {
    super(1, k -> k, k -> 1, (k, n) -> 1,
      true, false, Statistic.FIRST);
  }
}

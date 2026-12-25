package irvine.oeis.a369;

import irvine.oeis.BinomialProductPeaks;

/**
 * A369770 a(n) is the maximal coefficient in the expansion of Product_{k=1..n} (1+k*x)^k.
 * @author Gregory Morse
 */
public class A369770 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A369770() {
    super(1, k -> 1, k -> k, (k, n) -> k,
      false, false, Statistic.MAX);
  }
}

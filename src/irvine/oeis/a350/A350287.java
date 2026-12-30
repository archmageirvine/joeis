package irvine.oeis.a350;

import irvine.oeis.gf.SignedSumSequence;

/**
 * A350287 Number of solutions to +-1 +- 3 +- 6 +- 10 +- ... +- n*(n + 1)/2 = 0 or 1.
 * @author Gregory Morse
 */
public class A350287 extends SignedSumSequence {

  /** Construct the sequence. */
  public A350287() {
    super(0, k -> k * (k + 1) / 2, 1, false, n -> (n & 3) == 1 ? 1 : 0);
  }
}

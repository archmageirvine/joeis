package irvine.oeis.a292;

import irvine.oeis.gf.SignedSumSequence;

/**
 * A292474 Number of solutions to +-1 +- 5 +- 12 +- ... +- n*(3*n-1)/2 = 0.
 * @author Gregory Morse
 */
public class A292474 extends SignedSumSequence {

  /** Construct the sequence. */
  public A292474() {
    super(0, k -> k * (3 * k - 1) / 2, 1, false, n -> 0);
  }
}

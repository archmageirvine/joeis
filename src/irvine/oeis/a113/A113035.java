package irvine.oeis.a113;

import irvine.oeis.gf.SignedSumSequence;

/**
 * A113035 Number of ways the set {1,2,...,n} can be split into two subsets of which the sum of one is twice the sum of the other.
 * @author Gregory Morse
 */
public class A113035 extends SignedSumSequence {

  /** Construct the sequence. */
  public A113035() {
    // The difference is one third of the total. If the total is 1 mod 3,
    // rounding down gives the wrong parity, hence zero solutions.
    super(1, k -> k, 1, false, n -> n * (n + 1) / 6);
  }
}

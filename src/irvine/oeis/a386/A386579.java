package irvine.oeis.a386;

import irvine.oeis.HeinzWords;

/**
 * A386579 Number of permutations of row n of A305936 (a multiset whose multiplicities are the prime indices of n) with k adjacent unequal parts.
 * @author Gregory Morse
 */
public class A386579 extends HeinzWords {

  /** Construct the sequence. */
  public A386579() {
    super(2, p -> pairs(p, false));
  }
}

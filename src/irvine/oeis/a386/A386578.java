package irvine.oeis.a386;

import irvine.oeis.HeinzWords;

/**
 * A386578 Irregular triangle read by rows where T(n,k) is the number of permutations of row n of A305936 (a multiset whose multiplicities are the prime indices of n) with k adjacent equal parts.
 * @author Gregory Morse
 */
public class A386578 extends HeinzWords {

  /** Construct the sequence. */
  public A386578() {
    super(2, p -> pairs(p, true));
  }
}

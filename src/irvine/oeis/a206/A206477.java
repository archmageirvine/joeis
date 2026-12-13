package irvine.oeis.a206;

import irvine.oeis.CircularDistinctWindowSumPermutations;

/**
 * A206477 (Number of permutations of {1,2,...,n} for which sums of three consecutive numbers (with wraparound) are all distinct)/2n.
 * @author Gregory Morse
 */
public class A206477 extends CircularDistinctWindowSumPermutations {

  /** Construct the sequence. */
  public A206477() {
    super(3);
  }
}

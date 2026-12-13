package irvine.oeis.a206;

import irvine.oeis.CircularDistinctWindowSumPermutations;

/**
 * A206480 (Number of permutations of {1,2,...,n} for which sums of five consecutive numbers (with wraparound) are all distinct)/2n.
 * @author Gregory Morse
 */
public class A206480 extends CircularDistinctWindowSumPermutations {

  /** Construct the sequence. */
  public A206480() {
    super(5);
  }
}

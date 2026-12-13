package irvine.oeis.a206;

import irvine.oeis.CircularDistinctWindowSumPermutations;

/**
 * A206478 (Number of permutations of {1,2,...,n} for which sums of four consecutive numbers (with wraparound) are all distinct)/2n.
 * @author Gregory Morse
 */
public class A206478 extends CircularDistinctWindowSumPermutations {

  /** Construct the sequence. */
  public A206478() {
    super(4);
  }
}

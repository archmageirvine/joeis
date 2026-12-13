package irvine.oeis.a147;

import irvine.oeis.DistinctAdjacentSumPermutations;

/**
 * A147921 Number of permutations of floor(i*7/5), i=0..n-1, with all sums of two adjacent terms unique.
 * @author Gregory Morse
 */
public class A147921 extends DistinctAdjacentSumPermutations {

  /** Construct the sequence. */
  public A147921() {
    super(7, 5);
  }
}

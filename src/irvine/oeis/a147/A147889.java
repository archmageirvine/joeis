package irvine.oeis.a147;

import irvine.oeis.DistinctAdjacentSumPermutations;

/**
 * A147889 Number of permutations of floor(i*8/5), i=0..n-1, with all sums of two adjacent terms unique.
 * @author Gregory Morse
 */
public class A147889 extends DistinctAdjacentSumPermutations {

  /** Construct the sequence. */
  public A147889() {
    super(8, 5);
  }
}

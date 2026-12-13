package irvine.oeis.a147;

import irvine.oeis.DistinctAdjacentSumPermutations;

/**
 * A147917 Number of permutations of floor(i*4/3), i=0..n-1, with all sums of two adjacent terms unique.
 * @author Gregory Morse
 */
public class A147917 extends DistinctAdjacentSumPermutations {

  /** Construct the sequence. */
  public A147917() {
    super(4, 3);
  }
}

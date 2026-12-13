package irvine.oeis.a147;

import irvine.oeis.DistinctAdjacentSumPermutations;

/**
 * A147923 Number of permutations of floor(i*9/4), i=0..n-1, with all sums of two adjacent terms unique.
 * @author Gregory Morse
 */
public class A147923 extends DistinctAdjacentSumPermutations {

  /** Construct the sequence. */
  public A147923() {
    super(9, 4);
  }
}

package irvine.oeis.a147;

import irvine.oeis.DistinctAdjacentSumPermutations;

/**
 * A147924 Number of permutations of floor(i*9/7), i=0..n-1, with all sums of two adjacent terms unique.
 * @author Gregory Morse
 */
public class A147924 extends DistinctAdjacentSumPermutations {

  /** Construct the sequence. */
  public A147924() {
    super(9, 7);
  }
}

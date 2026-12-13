package irvine.oeis.a147;

import irvine.oeis.DistinctAdjacentSumPermutations;

/**
 * A147918 Number of permutations of floor(i*5/3), i=0..n-1, with all sums of two adjacent terms unique.
 * @author Gregory Morse
 */
public class A147918 extends DistinctAdjacentSumPermutations {

  /** Construct the sequence. */
  public A147918() {
    super(5, 3);
  }
}

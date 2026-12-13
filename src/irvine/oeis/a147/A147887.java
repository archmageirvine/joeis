package irvine.oeis.a147;

import irvine.oeis.DistinctAdjacentSumPermutations;

/**
 * A147887 Number of permutations of floor(i*7/4), i=0..n-1, with all sums of two adjacent terms unique.
 * @author Gregory Morse
 */
public class A147887 extends DistinctAdjacentSumPermutations {

  /** Construct the sequence. */
  public A147887() {
    super(7, 4);
  }
}

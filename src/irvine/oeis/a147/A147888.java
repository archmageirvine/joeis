package irvine.oeis.a147;

import irvine.oeis.DistinctAdjacentSumPermutations;

/**
 * A147888 Number of permutations of floor(i*7/6), i=0..n-1, with all sums of two adjacent terms unique.
 * @author Gregory Morse
 */
public class A147888 extends DistinctAdjacentSumPermutations {

  /** Construct the sequence. */
  public A147888() {
    super(7, 6);
  }
}

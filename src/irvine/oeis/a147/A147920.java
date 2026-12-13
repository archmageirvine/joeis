package irvine.oeis.a147;

import irvine.oeis.DistinctAdjacentSumPermutations;

/**
 * A147920 Number of permutations of floor(i*7/3), i=0..n-1, with all sums of two adjacent terms unique.
 * @author Gregory Morse
 */
public class A147920 extends DistinctAdjacentSumPermutations {

  /** Construct the sequence. */
  public A147920() {
    super(7, 3);
  }
}

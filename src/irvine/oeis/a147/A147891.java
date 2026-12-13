package irvine.oeis.a147;

import irvine.oeis.DistinctAdjacentSumPermutations;

/**
 * A147891 Number of permutations of floor(i*9/8), i=0..n-1, with all sums of two adjacent terms unique.
 * @author Gregory Morse
 */
public class A147891 extends DistinctAdjacentSumPermutations {

  /** Construct the sequence. */
  public A147891() {
    super(9, 8);
  }
}

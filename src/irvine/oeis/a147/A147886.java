package irvine.oeis.a147;

import irvine.oeis.DistinctAdjacentSumPermutations;

/**
 * A147886 Number of permutations of floor(i*5/4), i=0..n-1, with all sums of two adjacent terms unique.
 * @author Gregory Morse
 */
public class A147886 extends DistinctAdjacentSumPermutations {

  /** Construct the sequence. */
  public A147886() {
    super(5, 4);
  }
}

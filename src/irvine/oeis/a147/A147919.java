package irvine.oeis.a147;

import irvine.oeis.DistinctAdjacentSumPermutations;

/**
 * A147919 Number of permutations of floor(i*6/5), i=0..n-1, with all sums of two adjacent terms unique.
 * @author Gregory Morse
 */
public class A147919 extends DistinctAdjacentSumPermutations {

  /** Construct the sequence. */
  public A147919() {
    super(6, 5);
  }
}

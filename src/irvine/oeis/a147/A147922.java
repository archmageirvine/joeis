package irvine.oeis.a147;

import irvine.oeis.DistinctAdjacentSumPermutations;

/**
 * A147922 Number of permutations of floor(i*8/7), i=0..n-1, with all sums of two adjacent terms unique.
 * @author Gregory Morse
 */
public class A147922 extends DistinctAdjacentSumPermutations {

  /** Construct the sequence. */
  public A147922() {
    super(8, 7);
  }
}

package irvine.oeis.a147;

import irvine.oeis.DistinctAdjacentSumPermutations;

/**
 * A147885 Number of permutations of floor(i*5/2), i=0..n-1, with all sums of two adjacent terms unique.
 * @author Gregory Morse
 */
public class A147885 extends DistinctAdjacentSumPermutations {

  /** Construct the sequence. */
  public A147885() {
    super(5, 2);
  }
}

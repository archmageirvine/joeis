package irvine.oeis.a147;

import irvine.oeis.DistinctAdjacentSumPermutations;

/**
 * A147890 Number of permutations of floor(i*9/5), i=0..n-1, with all sums of two adjacent terms unique.
 * @author Gregory Morse
 */
public class A147890 extends DistinctAdjacentSumPermutations {

  /** Construct the sequence. */
  public A147890() {
    super(9, 5);
  }
}

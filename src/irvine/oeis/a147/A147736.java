package irvine.oeis.a147;

import irvine.math.z.Z;
import irvine.oeis.DistinctAdjacentSums;

/**
 * A147736 Number of permutations of 1..n with all sums of 2 through 2 adjacent terms squared respectively unique.
 * @author Gregory Morse
 */
public class A147736 extends DistinctAdjacentSums {

  /** Construct the sequence. */
  public A147736() {
    super(k -> Z.valueOf(k + 1L).square());
  }
}

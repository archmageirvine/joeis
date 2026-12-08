package irvine.oeis.a147;

import irvine.math.z.Z;
import irvine.oeis.DistinctAdjacentSums;

/**
 * A147731 Number of permutations of 0..n-1 with all sums of 2 through 2 adjacent terms squared respectively unique.
 * @author Gregory Morse
 */
public class A147731 extends DistinctAdjacentSums {

  /** Construct the sequence. */
  public A147731() {
    super(k -> Z.valueOf(k).square());
  }
}

package irvine.oeis.a147;

import irvine.math.z.Z;
import irvine.oeis.DistinctAdjacentSums;

/**
 * A147741 Number of permutations of 2..n+1 with all sums of 2 through 2 adjacent terms squared respectively unique.
 * @author Gregory Morse
 */
public class A147741 extends DistinctAdjacentSums {

  /** Construct the sequence. */
  public A147741() {
    super(k -> Z.valueOf(k + 2L).square());
  }
}

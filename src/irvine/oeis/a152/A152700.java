package irvine.oeis.a152;

import irvine.math.z.Z;
import irvine.oeis.DistinctWindowSums;

/**
 * A152700 Number of permutations of floor(i*7/2), i=0..n-1, with all sums of 8 adjacent terms unique.
 * @author Gregory Morse
 */
public class A152700 extends DistinctWindowSums {

  /** Construct the sequence. */
  public A152700() {
    super(8, k -> Z.valueOf((long) k * 7 / 2));
  }
}

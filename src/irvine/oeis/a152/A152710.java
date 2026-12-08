package irvine.oeis.a152;

import irvine.math.z.Z;
import irvine.oeis.DistinctWindowSums;

/**
 * A152710 Number of permutations of floor(i*9/5), i=0..n-1, with all sums of 8 adjacent terms unique.
 * @author Gregory Morse
 */
public class A152710 extends DistinctWindowSums {

  /** Construct the sequence. */
  public A152710() {
    super(8, k -> Z.valueOf((long) k * 9 / 5));
  }
}

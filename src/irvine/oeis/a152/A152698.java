package irvine.oeis.a152;

import irvine.math.z.Z;
import irvine.oeis.DistinctWindowSums;

/**
 * A152698 Number of permutations of floor(i*5/4), i=0..n-1, with all sums of 8 adjacent terms unique.
 * @author Gregory Morse
 */
public class A152698 extends DistinctWindowSums {

  /** Construct the sequence. */
  public A152698() {
    super(8, k -> Z.valueOf((long) k * 5 / 4));
  }
}

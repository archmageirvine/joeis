package irvine.oeis.a152;

import irvine.math.z.Z;
import irvine.oeis.DistinctWindowSums;

/**
 * A152693 Number of permutations of 0..n-1 with all sums of 8 adjacent terms unique.
 * @author Gregory Morse
 */
public class A152693 extends DistinctWindowSums {

  /** Construct the sequence. */
  public A152693() {
    super(8, Z::valueOf);
  }
}

package irvine.oeis.a277;

import irvine.math.Comparators;
import irvine.math.z.Z;
import irvine.oeis.OrderedPartitionProfile;

/**
 * A277231 Irregular triangular array T(n, k) giving in row n the so-called slope of the Ferrers diagram of the k-th partition of n into distinct parts. The partitions of n are taken in Abramowitz-Stegun order but with decreasing parts. See a comment for the definition of this 'slope'.
 * @author Gregory Morse
 */
public class A277231 extends OrderedPartitionProfile {

  private static Z slope(final int[] p) {
    int k = 1;
    while (k < p.length && p[k - 1] == p[k] + 1) {
      ++k;
    }
    return Z.valueOf(k);
  }

  /** Construct the sequence. */
  public A277231() {
    super(1, Comparators.ABRAHAM_STEGUN, true, A277231::slope);
  }
}

package irvine.oeis.a115;

import irvine.math.Comparators;
import irvine.math.z.Z;
import irvine.oeis.OrderedPartitionProfile;

/**
 * A115721 Table of Durfee square of partitions in Abramowitz and Stegun order.
 * @author Gregory Morse
 */
public class A115721 extends OrderedPartitionProfile {

  private static Z durfee(final int[] p) {
    int k = 0;
    while (k < p.length && p[k] > k) {
      ++k;
    }
    return Z.valueOf(k);
  }

  /** Construct the sequence. */
  public A115721() {
    super(0, Comparators.ABRAHAM_STEGUN, false, A115721::durfee);
  }
}

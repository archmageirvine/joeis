package irvine.oeis.a105;

import irvine.math.Comparators;
import irvine.math.z.Z;
import irvine.oeis.OrderedPartitionProfile;

/**
 * A105805 Irregular triangle read by rows: T(n,k) is the Dyson's rank of the k-th partition of n in Abramowitz-Stegun order.
 * @author Gregory Morse
 */
public class A105805 extends OrderedPartitionProfile {

  /** Construct the sequence. */
  public A105805() {
    super(1, Comparators.ABRAHAM_STEGUN, false, p -> Z.valueOf(p[0] - p.length));
  }
}

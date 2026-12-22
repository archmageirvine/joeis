package irvine.oeis.a179;

import irvine.math.Comparators;
import irvine.math.z.Z;
import irvine.oeis.OrderedPartitionProfile;

/**
 * A179864 Irregular triangle: T(n,k) is the largest hook size of the k-th partition of n listed in Abramowitz and Stegun order, read by rows, 1 &lt;= k &lt;= A000041(n).
 * @author Gregory Morse
 */
public class A179864 extends OrderedPartitionProfile {

  /** Construct the sequence. */
  public A179864() {
    super(1, Comparators.ABRAHAM_STEGUN, false, p -> Z.valueOf(p[0] + (long) p.length - 1));
  }
}

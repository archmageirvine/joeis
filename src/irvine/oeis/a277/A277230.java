package irvine.oeis.a277;

import irvine.math.Comparators;
import irvine.math.z.Z;
import irvine.oeis.OrderedPartitionProfile;

/**
 * A277230 Irregular triangular array T(n, k) giving in row n the base of the Ferrers diagram of the k-th partition of n into distinct parts. The partitions of n are taken in Abramowitz-Stegun order but with decreasing parts. T(n, k) is the smallest part of the k-th partition of n into distinct parts.
 * @author Gregory Morse
 */
public class A277230 extends OrderedPartitionProfile {

  /** Construct the sequence. */
  public A277230() {
    super(1, Comparators.ABRAHAM_STEGUN, true, p -> Z.valueOf(p[p.length - 1]));
  }
}

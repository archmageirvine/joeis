package irvine.oeis.a339;

import irvine.math.Comparators;
import irvine.oeis.OrderedPartitionProfile;

/**
 * A339677 Partition array: T(n, k) is the number of aperiodic necklaces (Lyndon words) on a multiset of colored beads (of size n) whose color multiplicities form the k-th partition of n in Abramowitz-Stegun order.
 * @author Gregory Morse
 */
public class A339677 extends OrderedPartitionProfile {

  /** Construct the sequence. */
  public A339677() {
    super(1, Comparators.ABRAHAM_STEGUN, false, p -> necklaces(p, true));
  }
}

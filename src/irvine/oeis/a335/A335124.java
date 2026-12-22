package irvine.oeis.a335;

import irvine.math.Comparators;
import irvine.math.z.Z;
import irvine.oeis.OrderedPartitionProfile;

/**
 * A335124 Minimum part of the n-th reversed integer partition in Abramowitz-Stegun order; a(0) = 0.
 * @author Gregory Morse
 */
public class A335124 extends OrderedPartitionProfile {

  /** Construct the sequence. */
  public A335124() {
    super(0, Comparators.ABRAHAM_STEGUN, false, p -> p.length == 0 ? Z.ZERO : Z.valueOf(p[p.length - 1]));
  }
}

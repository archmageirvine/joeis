package irvine.oeis.a335;

import irvine.math.Comparators;
import irvine.math.z.Z;
import irvine.oeis.OrderedPartitionProfile;

/**
 * A335123 Minimum part of the n-th integer partition in Abramowitz-Stegun order (sum/length/lex); a(0) = 0.
 * @author Gregory Morse
 */
public class A335123 extends OrderedPartitionProfile {

  /** Construct the sequence. */
  public A335123() {
    super(0, Comparators.INCREASING_LENGTH_DECREASING_VALUE, false,
            p -> p.length == 0 ? Z.ZERO : Z.valueOf(p[p.length - 1]));
  }
}

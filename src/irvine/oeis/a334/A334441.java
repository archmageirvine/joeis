package irvine.oeis.a334;

import irvine.math.Comparators;
import irvine.math.z.Z;
import irvine.oeis.OrderedPartitionProfile;

/**
 * A334441 Maximum part of the n-th integer partition in Abramowitz-Stegun (sum/length/lex) order; a(0) = 0.
 * @author Gregory Morse
 */
public class A334441 extends OrderedPartitionProfile {

  /** Construct the sequence. */
  public A334441() {
    super(0, Comparators.INCREASING_LENGTH_DECREASING_VALUE, false,
            p -> p.length == 0 ? Z.ZERO : Z.valueOf(p[0]));
  }
}

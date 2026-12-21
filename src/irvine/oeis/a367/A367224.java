package irvine.oeis.a367;

import irvine.math.z.Z;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A367224 Numbers m with a divisor whose prime indices sum to bigomega(m).
 * @author Gregory Morse
 */
public class A367224 extends HeinzPartitionSequence {

  static boolean hasLengthSum(final int[] p) {
    Z sums = Z.ONE;
    for (final int v : p) {
      if (v <= p.length) {
        sums = sums.or(sums.shiftLeft(v));
      }
    }
    return sums.testBit(p.length);
  }

  /** Construct the sequence. */
  public A367224() {
    super(true, A367224::hasLengthSum);
  }
}

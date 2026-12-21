package irvine.oeis.a364;

import irvine.math.z.Z;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A364531 Positive integers with no prime index equal to the sum of prime indices of any nonprime divisor.
 * @author Gregory Morse
 */
public class A364531 extends HeinzPartitionSequence {

  static boolean hasSum(final int[] p) {
    Z sums = Z.ONE;
    for (int j = p.length - 1; j >= 0; --j) {
      final int v = p[j];
      if ((j == p.length - 1 || v != p[j + 1]) && sums.testBit(v)) {
        return true;
      }
      sums = sums.or(sums.shiftLeft(v));
    }
    return false;
  }

  /** Construct the sequence. */
  public A364531() {
    super(true, p -> !hasSum(p));
  }
}

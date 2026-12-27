package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A341011 a(n) is the smallest positive number m not yet in the sequence with the property that the sum of the even digits of m and the sum of the odd digits of m differ by n.
 * @author Gregory Morse
 */
public class A341011 extends Sequence0 {

  private long mN = -1;

  private static boolean possible(final long score, final int length) {
    // With k odd digits the sums run from 9*k-8*length to 9*k in steps of two.
    final long minOdd = Math.max(0, -Math.floorDiv(-score, 9));
    final long maxOdd = Math.min(length, Math.floorDiv(score + 8L * length, 9));
    return minOdd + ((score - minOdd) & 1) <= maxOdd;
  }

  private static String least(final long target, final int length) {
    long score = target;
    final StringBuilder word = new StringBuilder(length);
    for (int left = length; left > 0; --left) {
      int d = left == length ? 1 : 0;
      for (; d <= 9; ++d) {
        final long rest = score - ((d & 1) == 0 ? -d : d);
        if (possible(rest, left - 1)) {
          word.append(d);
          score = rest;
          break;
        }
      }
      if (d == 10) {
        return null;
      }
    }
    return word.toString();
  }

  @Override
  public Z next() {
    ++mN;
    for (int k = Math.max(1, Math.toIntExact((mN + 8) / 9)); ; ++k) {
      final String positive = least(mN, k);
      final String negative = mN == 0 ? positive : least(-mN, k);
      if (positive != null && (negative == null || positive.compareTo(negative) <= 0)) {
        return new Z(positive);
      }
      if (negative != null) {
        return new Z(negative);
      }
    }
  }
}

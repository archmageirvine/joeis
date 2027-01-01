package irvine.oeis.a339;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a002.A002113;

/**
 * A339507 Number of subsets of {1..n} whose sum is a decimal palindrome.
 * @author Gregory Morse
 */
public class A339507 extends Sequence0 {

  private int mN = -1;
  private Z[] mCounts = {Z.ONE};

  @Override
  public Z next() {
    if (++mN > 0) {
      final int len = mCounts.length;
      mCounts = Arrays.copyOf(mCounts, len + mN);
      Arrays.fill(mCounts, len, mCounts.length, Z.ZERO);
      for (int k = len - 1; k >= 0; --k) {
        mCounts[k + mN] = mCounts[k + mN].add(mCounts[k]);
      }
    }
    Z sum = Z.ZERO;
    final A002113 palindromes = new A002113();
    for (Z p = palindromes.next(); p.compareTo(mCounts.length) < 0; p = palindromes.next()) {
      sum = sum.add(mCounts[p.intValue()]);
    }
    return sum;
  }
}

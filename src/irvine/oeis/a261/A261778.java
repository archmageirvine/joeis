package irvine.oeis.a261;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A261778 Positive numbers n such that (digitsum(n))^2 equals (product of digits(n))^3.
 * @author Gregory Morse
 */
public class A261778 extends Sequence1 {

  private final TreeSet<Z> mPending = new TreeSet<>();
  private int mLength = 0;

  private void search(final Z n, final int len, final long sum, final long product) {
    // The product of positive digits is at least 1 + sum(d - 1).
    if (sum < len || sum > 9L * len || sum - len >= product) {
      return;
    }
    if (len == 0) {
      if (product == 1) {
        mPending.add(n);
      }
      return;
    }
    for (int d = 1; d <= 9; ++d) {
      if (product % d == 0) {
        search(n.multiply(10).add(d), len - 1, sum - d, product / d);
      }
    }
  }

  @Override
  public Z next() {
    while (mPending.isEmpty()) {
      ++mLength;
      // The sum and product must be the cube and square of the same integer.
      for (long k = 1; k * k * k <= 9L * mLength; ++k) {
        search(Z.ZERO, mLength, k * k * k, k * k);
      }
    }
    return mPending.pollFirst();
  }
}

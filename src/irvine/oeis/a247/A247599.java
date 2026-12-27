package irvine.oeis.a247;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A247599 Number of ways of writing n as a sum: n = 2^0*k(0)^3 + 2^1*k(1)^3 + 2^2*k(2)^3 + ... where the k's are nonnegative integers.
 * @author Gregory Morse
 */
public class A247599 extends Sequence0 {

  private final List<Z> mCounts = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mCounts.size();
    Z sum = n == 0 ? Z.ONE : Z.ZERO;
    // Remove the first cube and halve the remainder.
    for (long k = n & 1; k * k * k <= n && n > 0; k += 2) {
      sum = sum.add(mCounts.get((int) ((n - k * k * k) / 2)));
    }
    mCounts.add(sum);
    return sum;
  }
}

package irvine.oeis.a387;

import java.util.ArrayList;
import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A387179 Number of twice-partitions of n into distinct constant partitions.
 * @author Gregory Morse
 */
public class A387179 extends Sequence0 {

  private final ArrayList<Z> mCounts = new ArrayList<>();
  private Z[] mLog = new Z[0];

  private void expand(final int size) {
    // Each copy of part k must receive a different one of tau(k) constant
    // partitions. Thus the local factor has falling factorial coefficients.
    // Accumulate x F'(x) / F(x) for the product of these factors.
    mLog = new Z[size];
    Arrays.fill(mLog, Z.ZERO);
    for (int k = 1; k < size; ++k) {
      final int d = Functions.SIGMA0.i(k);
      final Z[] c = new Z[Math.min(d, (size - 1) / k) + 1];
      c[0] = Z.ONE;
      for (int i = 1; i < c.length; ++i) {
        c[i] = c[i - 1].multiply(d + 1 - i);
      }
      final Z[] log = new Z[(size - 1) / k + 1];
      for (int j = 1; j < log.length; ++j) {
        Z t = j < c.length ? c[j].multiply(j) : Z.ZERO;
        for (int i = 1; i < j && i < c.length; ++i) {
          t = t.subtract(c[i].multiply(log[j - i]));
        }
        log[j] = t;
        mLog[j * k] = mLog[j * k].add(t.multiply(k));
      }
    }
  }

  @Override
  public Z next() {
    final int n = mCounts.size();
    if (n == mLog.length) {
      expand(Math.max(16, 2 * n));
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(mLog[k].multiply(mCounts.get(n - k)));
    }
    final Z result = n == 0 ? Z.ONE : sum.divide(n);
    mCounts.add(result);
    return result;
  }
}

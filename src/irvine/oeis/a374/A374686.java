package irvine.oeis.a374;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A374686 Number of integer compositions of n whose leaders of strictly increasing runs are identical.
 * @author Gregory Morse
 */
public class A374686 extends Sequence0 {

  protected enum Order {
    EQUAL, STRICT, WEAK
  }

  private final boolean mIncreasing;
  private final Order mOrder;
  private final List<Z[]> mParts = new ArrayList<>();
  private final List<Z[]> mCounts = new ArrayList<>();

  protected A374686(final boolean increasing, final Order order) {
    mIncreasing = increasing;
    mOrder = order;
  }

  /** Construct the sequence. */
  public A374686() {
    this(true, Order.EQUAL);
  }

  // After the leader k, the remaining parts of a strict run form a subset
  // of the integers greater than k (increasing) or less than k (decreasing).
  private Z tails(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    final Z[] row = mParts.get(n);
    return mIncreasing ? (k < n ? row[k + 1] : Z.ZERO) : row[Math.min(k - 1, n)];
  }

  @Override
  public Z next() {
    final int n = mParts.size();
    final Z[] parts = new Z[n + 2];
    parts[0] = Z.ZERO;
    parts[n + 1] = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      final int k = mIncreasing ? n + 1 - j : j;
      parts[k] = parts[mIncreasing ? k + 1 : k - 1].add(tails(n - k, k));
    }
    mParts.add(parts);

    // Remove the run with smallest leader (last if increasing, first otherwise).
    final Z[] counts = new Z[n + 2];
    counts[n + 1] = Z.ZERO;
    Z total = n == 0 ? Z.ONE : Z.ZERO;
    for (int k = n; k >= 1; --k) {
      final int next = mOrder == Order.STRICT ? k + 1 : k;
      Z sum = tails(n - k, k);
      for (int j = 0; j <= n - k - next; ++j) {
        final Z t = tails(j, k);
        if (!t.isZero()) {
          sum = sum.add(t.multiply(mCounts.get(n - k - j)[next]));
        }
      }
      total = total.add(sum);
      counts[k] = mOrder == Order.EQUAL ? sum : total;
    }
    mCounts.add(counts);
    return total;
  }
}

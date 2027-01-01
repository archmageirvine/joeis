package irvine.oeis.a403;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403601 Number of forcibly connected graphical partitions of 2n.
 * @author Sean A. Irvine
 */
public class A403601 extends Sequence0 {

  private int mN = -1;

  // Erdos-Gallai test. The degree sequence must be decreasing.
  private boolean graphical(final int[] d) {
    int sum = 0;
    for (final int x : d) {
      sum += x;
    }
    if ((sum & 1) != 0) {
      return false;
    }

    int lhs = 0;
    for (int k = 1; k <= d.length; ++k) {
      lhs += d[k - 1];
      int rhs = k * (k - 1);
      for (int j = k; j < d.length; ++j) {
        rhs += Math.min(d[j], k);
      }
      if (lhs > rhs) {
        return false;
      }
    }
    return true;
  }

  // Test whether a degree sequence is forcibly connected.
  private boolean forciblyConnected(final int[] d) {
    final int n = d.length;
    if (n < 4) {
      return true;
    }

    // Enumerate submultisets of sizes 2 through floor(n/2).
    final int[] a = new int[n];
    return !split(d, 0, 0, 0, a);
  }

  private boolean split(final int[] d, final int pos, final int size, final int start, final int[] a) {
    final int n = d.length;
    if (size > 0 && size <= n / 2) {
      if (size >= 2 && size + (n - start) >= 2) {
        // Check whether the selected part is graphical.
        final int[] left = new int[size];
        System.arraycopy(a, 0, left, 0, size);
        if (graphical(left)) {
          final int[] right = new int[n - size];
          int p = 0;
          int q = 0;
          for (final int j : d) {
            if (q < size && j == a[q]) {
              ++q;
            } else {
              right[p++] = j;
            }
          }
          if (p == right.length && graphical(right)) {
            return true;
          }
        }
      }
    }
    if (size >= n / 2 || pos >= n) {
      return false;
    }
    for (int i = start; i < n; ++i) {
      if (i > start && d[i] == d[i - 1]) {
        continue;
      }
      a[pos] = d[i];
      if (split(d, pos + 1, size + 1, i + 1, a)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    long count = 0;
    final IntegerPartition part = new IntegerPartition(2 * mN);
    int[] p;
    while ((p = part.next()) != null) {
      if (graphical(p) && forciblyConnected(p)) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}

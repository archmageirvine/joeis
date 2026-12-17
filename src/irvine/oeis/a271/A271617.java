package irvine.oeis.a271;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A271617 T(n,k) = Number of ways to reciprocally link elements of an n X n X n triangular array with themselves or a neighbor, with no more than k elements linked to themselves.
 * @author Gregory Morse
 */
public class A271617 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A271617() {
    super(1);
  }

  private static void add(final Z[] row, final int mask, final Z value) {
    row[mask] = row[mask] == null ? value : row[mask].add(value);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (n > 30) {
      throw new UnsupportedOperationException();
    }
    // A bit marks a cell already matched to a preceding cell. At a free
    // cell either leave a singleton or match it to the right or below.
    final int limit = Math.min(k, n * (n + 1) / 2);
    Z[][] counts = new Z[limit + 1][1];
    counts[0][0] = Z.ONE;
    for (int r = 1; r <= n; ++r) {
      for (int c = 1; c <= r; ++c) {
        final Z[][] next = new Z[limit + 1][1 << (r == n ? r - c : r + 1)];
        for (int j = 0; j <= limit; ++j) {
          final Z[] row = counts[j];
          for (int mask = 0; mask < row.length; ++mask) {
            final Z value = row[mask];
            if (value != null) {
              final int rest = mask >>> 1;
              if ((mask & 1) != 0) {
                add(next[j], rest, value);
              } else {
                if (j < limit) {
                  add(next[j + 1], rest, value);
                }
                if (c < r && (rest & 1) == 0) {
                  add(next[j], rest | 1, value);
                }
                if (r < n) {
                  if ((rest & (1 << (r - 1))) == 0) {
                    add(next[j], rest | (1 << (r - 1)), value);
                  }
                  add(next[j], rest | (1 << r), value);
                }
              }
            }
          }
        }
        counts = next;
      }
    }
    Z total = Z.ZERO;
    for (final Z[] row : counts) {
      if (row[0] != null) {
        total = total.add(row[0]);
      }
    }
    return total;
  }
}

package irvine.oeis.a243;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A243025 Fixed points of the transform n = d_(k)*10^(k-1) + d_(k-1)*10^(k-2) + ... + d_(2)*10 + d_(1) -&gt; Sum_{i=1..k-1}{d_(i)^d(i+1)}+d(k)^d(1) (A243023).
 * @author Georg Fischer, Gregory Morse
 */
public class A243025 extends FiniteSequence {

  private static final long[][] POW = new long[10][10];

  static {
    for (int d = 0; d < 10; ++d) {
      POW[d][0] = 1;
      for (int k = 1; k < 10; ++k) {
        POW[d][k] = POW[d][k - 1] * d;
      }
    }
  }

  // Include leading zeros in the right half.
  private static long weight(final int n, final int place, final boolean cyclic) {
    long sum = cyclic ? 0 : n % 10;
    for (int d = n, p = place; p > 1; d /= 10, p /= 10) {
      final int a = d / 10 % 10;
      final int b = d % 10;
      sum += cyclic ? POW[b][a] : a + POW[a][b];
    }
    return sum;
  }

  /**
   * Fixed points of a sum of adjacent digit powers.
   * @param cyclic use cyclic right-to-left powers, otherwise left-to-right powers plus the digit sum
   */
  protected A243025(final boolean cyclic) {
    super(1, FINITE, new Z[0]);
    for (int n = 1; n < 10; ++n) {
      if (!cyclic || POW[n][n] == n) {
        add(Z.valueOf(n));
      }
    }
    // d*(9^9+9) < 10^(d-1) for d >= 11. Split each candidate into
    // two halves, fixing both leading digits to separate the boundary terms.
    final TreeSet<Long> values = new TreeSet<>();
    int left = 1;
    int right = 1;
    for (int d = 2; d <= 10; ++d) {
      for (int a = 1; a < 10; ++a) {
        for (int b = 0; b < 10; ++b) {
          final Map<Long, List<Long>> prefixes = new HashMap<>();
          for (int x = a * left; x < (a + 1) * left; ++x) {
            final long hi = 10L * right * x;
            final long key = hi - weight(x, left, cyclic) - (cyclic ? POW[b][x % 10] : POW[x % 10][b]);
            prefixes.computeIfAbsent(key, k -> new ArrayList<>()).add(hi);
          }
          for (int y = b * right; y < (b + 1) * right; ++y) {
            final long key = weight(y, right, cyclic) - y + (cyclic ? POW[a][y % 10] : 0);
            final List<Long> matches = prefixes.get(key);
            if (matches != null) {
              for (final long hi : matches) {
                values.add(hi + y);
              }
            }
          }
        }
      }
      if (left == right) {
        right *= 10;
      } else {
        left *= 10;
      }
    }
    for (final long n : values) {
      add(Z.valueOf(n));
    }
  }

  /** Construct the sequence. */
  public A243025() {
    this(true);
  }
}

package irvine.oeis.a306;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A306304 Least number m such that A323835(m) = n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A306304 extends FiniteSequence {

  /** Construct the sequence. */
  public A306304() {
    super(-1, FINITE, new int[0]);
    final long[] first = new long[66];
    Arrays.fill(first, Long.MAX_VALUE);
    final byte[] memo = new byte[1000000];
    // Handle nontermination and the two images whose obvious preimages
    // are already terminal: 0 and 2 would give starting values 0 and 1.
    first[1] = 0;
    boolean zero = false;
    boolean two = false;
    for (int n = 2; !zero || !two || first[0] == Long.MAX_VALUE; ++n) {
      final long image = unique(2L * n);
      zero |= image == 0;
      two |= image == 2;
      final int index = steps(n, memo, 0) + 1;
      first[index] = Math.min(first[index], n);
    }
    search(first, memo, 0, 0);
    for (final long n : first) {
      add(Z.valueOf(n));
    }
  }

  private static long unique(long n) {
    int seen = 0;
    int repeated = 0;
    for (long m = n; m > 0; m /= 10) {
      final int bit = 1 << (m % 10);
      repeated |= seen & bit;
      seen |= bit;
    }
    long result = 0;
    long place = 1;
    while (n > 0) {
      final long d = n % 10;
      if ((repeated & (1 << d)) == 0) {
        result += place * d;
        place *= 10;
      }
      n /= 10;
    }
    return result;
  }

  private static int steps(final long n, final byte[] memo, final int depth) {
    if (n <= 1) {
      return 0;
    }
    // Chai Wah Wu's bound in A323835.
    if (depth == 64) {
      return -1;
    }
    if (n < memo.length && memo[(int) n] != 0) {
      return memo[(int) n];
    }
    final int s = steps(unique(2 * n), memo, depth + 1);
    final int result = s < 0 ? -1 : s + 1;
    if (n < memo.length) {
      memo[(int) n] = (byte) result;
    }
    return result;
  }

  private static void search(final long[] first, final byte[] memo, final long y, final int used) {
    // Enumerate the distinct-digit outputs y of the first step, rather than all inputs.
    if (y != 0 && y != 2) {
      final int s = steps(y, memo, 0);
      if (s >= 0 && s < 64) {
        if ((y & 1) == 0) {
          first[s + 2] = Math.min(first[s + 2], y / 2);
        } else if (5 * y < first[s + 2]) {
          // The last digit of 2m must be a deleted even digit. Keep it
          // and one other copy; deleting all other extras can only decrease m.
          for (int d = 0; d < 10; d += 2) {
            if ((used & (1 << d)) == 0) {
              for (long p = 1; p <= y || (d != 0 && p / 10 <= y); p *= 10) {
                final long v = ((y / p * 10 + d) * p + y % p) * 10 + d;
                first[s + 2] = Math.min(first[s + 2], v / 2);
              }
            }
          }
        }
      }
    }
    for (int d = y == 0 ? 1 : 0; d < 10; ++d) {
      if ((used & (1 << d)) == 0) {
        search(first, memo, 10 * y + d, used | (1 << d));
      }
    }
  }
}

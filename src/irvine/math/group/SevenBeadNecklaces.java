package irvine.math.group;

import irvine.math.z.Z;

/**
 * Seven-bead necklaces with zero sum and bounded first and second differences.
 * @author Gregory Morse
 */
public final class SevenBeadNecklaces {

  private SevenBeadNecklaces() {
  }

  private static long triangle(final long n) {
    return n >= 0 ? (n + 1) * (n + 2) / 2 : 0;
  }

  private static long boundedSum(final int sum, final int l0, final int h0, final int l1, final int h1,
                                 final int l2, final int h2) {
    final int a = h0 - l0 + 1;
    final int b = h1 - l1 + 1;
    final int c = h2 - l2 + 1;
    final long s = Math.min(sum - l0 - l1 - (long) l2, h0 + (long) h1 + h2 - sum);
    if (s < 0 || a <= 0 || b <= 0 || c <= 0) {
      return 0;
    }
    // Taking the nearer endpoint makes the three-way intersection empty.
    return triangle(s) - triangle(s - a) - triangle(s - b) - triangle(s - c)
      + triangle(s - a - b) + triangle(s - a - c) + triangle(s - b - c);
  }

  private static Z labeled(final int k) {
    final int width = 2 * k + 1;
    final int[][] low = new int[width][width];
    final int[][] high = new int[width][width];
    for (int x = -k; x <= k; ++x) {
      for (int y = -k; y <= k; ++y) {
        low[k + x][k + y] = Math.max(Math.max(-k, Math.max(x, y) - k), (x + y - k + 1) >> 1);
        high[k + x][k + y] = Math.min(Math.min(k, Math.min(x, y) + k), (x + y + k) >> 1);
      }
    }
    Z result = Z.ZERO;
    // Choose positions 0, 2, 4, 6 (a, c, e, g). Reversal exchanges the two endpoints
    // and sign reversal negates them; choose a >= |g| for each orbit of endpoint pairs.
    for (int a = 0; a <= k; ++a) {
      final int[] aLow = low[k + a];
      final int[] aHigh = high[k + a];
      for (int g = Math.max(-a, a - k); g <= a; ++g) {
        final int[] gLow = low[k + g];
        final int[] gHigh = high[k + g];
        final int nearA = 2 * a - g;
        final int nearG = 2 * g - a;
        final int factor = a == 0 ? 1 : Math.abs(g) == a ? 2 : 4;
        long count = 0;
        for (int c = -k; c <= k; ++c) {
          final int bLo = Math.max(aLow[k + c], nearA - k);
          final int bHi = Math.min(aHigh[k + c], nearA + k);
          if (bLo > bHi) {
            continue;
          }
          final int[] cLow = low[k + c];
          final int[] cHigh = high[k + c];
          for (int e = -k; e <= k; ++e) {
            final int sum = -(a + c + e + g);
            final int fMid = sum - 2 * c;
            final int bMid = sum - 2 * e;
            // Because b+d+f=sum, bounds on b+d and d+f become bounds on f and b.
            final int l0 = Math.max(bLo, bMid - k);
            final int h0 = Math.min(bHi, bMid + k);
            final int l1 = cLow[k + e];
            final int h1 = cHigh[k + e];
            final int l2 = Math.max(gLow[k + e], Math.max(nearG, fMid) - k);
            final int h2 = Math.min(gHigh[k + e], Math.min(nearG, fMid) + k);
            count += boundedSum(sum, l0, h0, l1, h1, l2, h2);
          }
        }
        result = result.add(Z.valueOf(count).multiply(factor));
      }
    }
    return result;
  }

  private static Z reflected(final int k) {
    long count = 0;
    // The word is a,b,c,d,d,c,b. Its zero sum determines d.
    for (int a = 0; a <= k; a += 2) {
      for (int b = Math.max(-k, a - k / 2); b <= Math.min(k, a + k / 2); ++b) {
        for (int c = Math.max(-k, Math.max(b - k, 2 * b - a - k)); c <= Math.min(k, Math.min(b + k, 2 * b - a + k)); ++c) {
          final int d = -a / 2 - b - c;
          if (Math.abs(d) <= k && Math.abs(c - d) <= k && Math.abs(b - 2 * c + d) <= k) {
            count += a == 0 ? 1 : 2;
          }
        }
      }
    }
    return Z.valueOf(count);
  }

  /**
   * Count orbits for the given label radius.
   * @param k greatest absolute label
   * @param reversal whether reflections are included
   * @return orbit count
   */
  public static Z count(final int k, final boolean reversal) {
    // Every nonidentity rotation fixes just the constant zero word.
    final Z necklaces = labeled(k).add(6).divide(7);
    return reversal ? necklaces.add(reflected(k)).divide2() : necklaces;
  }
}

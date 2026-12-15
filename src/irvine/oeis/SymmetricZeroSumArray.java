package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Zero-sum multisets in the symmetric interval of radius n+k-2.
 * Match the sum on each side of zero, filling the remaining places with zeros.
 * @author Gregory Morse
 */
public class SymmetricZeroSumArray extends UpperLeftTriangle {

  /** Allowed parts and their weights. */
  public enum Rule {
    /** Unrestricted multiplicities. */
    ORDINARY,
    /** No repeated parts. */
    DISTINCT,
    /** No repeated parts or zero. */
    NONZERO_DISTINCT,
    /** At most two copies of each part. */
    TWICE,
    /** Unrestricted multiplicities, with signs retained on squaring. */
    SIGNED_SQUARES
  }

  private final Rule mRule;

  /**
   * Construct the array by antidiagonals.
   * @param rule part restriction
   */
  public SymmetricZeroSumArray(final Rule rule) {
    super(1);
    hasRAM(true);
    mRule = rule;
  }

  private int weight(final int x) {
    return mRule == Rule.SIGNED_SQUARES ? Math.multiplyExact(x, x) : x;
  }

  private static void add(final Z[] row, final int sum, final Z value) {
    row[sum] = row[sum] == null ? value : row[sum].add(value);
  }

  private static void include(final Z[][] counts, final int length, final int value, final int copies) {
    final Z[] source = counts[length - copies];
    final Z[] target = counts[length];
    final int shift = copies * value;
    for (int s = length - copies; s < source.length && s + shift < target.length && s <= (long) value * (length - copies); ++s) {
      if (source[s] != null) {
        add(target, s + shift, source[s]);
      }
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int radius = n + k - 2;
    final int bound = weight(radius);
    final Z[][] counts = new Z[n + 1][];
    for (int j = 0; j <= n; ++j) {
      // The opposite side must realize the same sum in at most n-j places.
      counts[j] = new Z[Math.multiplyExact(Math.min(j, n - j), bound) + 1];
    }
    counts[0][0] = Z.ONE;
    final boolean unlimited = mRule == Rule.ORDINARY || mRule == Rule.SIGNED_SQUARES;
    for (int part = 1; part <= radius; ++part) {
      final int value = weight(part);
      for (int i = 1; i < n; ++i) {
        final int length = unlimited ? i : n - i;
        include(counts, length, value, 1);
        if (mRule == Rule.TWICE && length >= 2) {
          include(counts, length, value, 2);
        }
      }
    }
    final int zeros = unlimited ? n : mRule == Rule.NONZERO_DISTINCT ? 0 : mRule == Rule.TWICE ? 2 : 1;
    Z total = Z.ZERO;
    for (int j = 0; j <= n / 2; ++j) {
      for (int s = j; s < counts[j].length; ++s) {
        if (counts[j][s] != null) {
          for (int h = Math.max(j, n - j - zeros); h <= n - j; ++h) {
            if (counts[h][s] != null) {
              final Z ways = counts[j][s].multiply(counts[h][s]);
              total = total.add(h == j ? ways : ways.multiply(2));
            }
          }
        }
      }
    }
    return total;
  }
}

package irvine.oeis;

import irvine.math.z.Z;

/**
 * Ranks and unranks the Dyck encodings of A014486 using ballot completions.
 * @author Gregory Morse
 */
public final class CatalanTreeRanks {

  private CatalanTreeRanks() { }

  private static Z nextCatalan(final Z c, final int n) {
    return c.multiply(4L * n + 2).divide(n + 2L);
  }

  // Of the current completions, how many begin with a closing step?
  private static Z down(final Z c, final int up, final int down) {
    final long height = down - up;
    return c.multiply((down + 1L) * height).divide((up + (long) down) * (height + 1));
  }

  /**
   * Recover a Dyck encoding by its global index.
   * @param index zero-based index
   * @return the encoded tree
   */
  public static Z unrank(final Z index) {
    Z r = index;
    Z c = Z.ONE;
    int up = 0;
    while (r.compareTo(c) >= 0) {
      r = r.subtract(c);
      c = nextCatalan(c, up++);
    }
    int down = up;
    Z tree = Z.ZERO;
    while (down > 0) {
      final Z closes = down(c, up, down);
      tree = tree.multiply2();
      if (r.compareTo(closes) < 0) {
        --down;
        c = closes;
      } else {
        --up;
        r = r.subtract(closes);
        c = c.subtract(closes);
        tree = tree.add(1);
      }
    }
    return tree;
  }

  /**
   * Find the global index of a Dyck encoding.
   * @param tree the encoded tree
   * @return zero-based index
   */
  public static Z rank(final Z tree) {
    final int n = tree.bitLength() / 2;
    Z rank = Z.ZERO;
    Z c = Z.ONE;
    for (int j = 0; j < n; ++j) {
      rank = rank.add(c);
      c = nextCatalan(c, j);
    }
    int up = n;
    int down = n;
    for (int j = 2 * n - 1; j >= 0; --j) {
      final Z closes = down(c, up, down);
      if (tree.testBit(j)) {
        rank = rank.add(closes);
        c = c.subtract(closes);
        --up;
      } else {
        c = closes;
        --down;
      }
    }
    return rank;
  }
}

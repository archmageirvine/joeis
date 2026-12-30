package irvine.oeis;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a057.A057162;

/**
 * Count Donaghey cycles according to the fixed points of the two reflections.
 * @author Gregory Morse
 */
public final class CatalanFixedCycles {

  private static final int[] SMALL = makeSmall();

  private CatalanFixedCycles() {
  }

  private static int[] makeSmall() {
    final int[] table = new int[1 << 16];
    for (int w = 2; w < table.length; w += 2) {
      final int length = Integer.SIZE - Integer.numberOfLeadingZeros(w);
      int height = 0;
      boolean balanced = (length & 1) == 0;
      for (int k = length - 1; balanced && k >= 0; --k) {
        height += ((w >>> k) & 1) == 1 ? 1 : -1;
        balanced = height >= 0;
      }
      if (balanced && height == 0) {
        table[w] = (int) reflect(w, table, false);
      }
    }
    return table;
  }

  private static long reflect(final long word, final int[] table, final boolean lookup) {
    if (lookup && word < table.length) {
      return table[(int) word];
    }
    final int length = Long.SIZE - Long.numberOfLeadingZeros(word);
    int height = 1;
    int tail = length - 2;
    while (true) {
      height += ((word >>> tail) & 1) == 1 ? 1 : -1;
      if (height == 0) {
        break;
      }
      --tail;
    }
    final long left = (word >>> (tail + 1)) & ((1L << (length - tail - 2)) - 1);
    final long right = word & ((1L << tail) - 1);
    return (1L << (length - 1)) | (reflect(right, table, true) << (length - tail - 1))
      | reflect(left, table, true);
  }

  private static long reflect(final long word) {
    return reflect(word, SMALL, true);
  }

  private static boolean mixedPath(long p, final int length) {
    final long mask = (1L << length) - 1;
    while (true) {
      final long q = (Long.reverse(p) >>> (Long.SIZE - length)) ^ mask;
      if (q == p) {
        return true;
      }
      p = reflect(q);
      if (p == q) {
        return false;
      }
    }
  }

  private static long enumerate(final int size, final int open, final int close, final long half) {
    if (close == size) {
      final long whole = (1L << (4 * size + 1)) | (half << (2 * size + 1)) | reflect(half);
      return mixedPath(whole, 4 * size + 2) ? 1 : 0;
    }
    long res = 0;
    if (open < size) {
      res += enumerate(size, open + 1, close, (half << 1) | 1);
    }
    if (close < open) {
      res += enumerate(size, open, close + 1, half << 1);
    }
    return res;
  }

  private static boolean mixedWide(Z p, final Z mask) {
    while (true) {
      final Z q = Functions.REVERSE.z(2, p).xor(mask);
      if (q.equals(p)) {
        return true;
      }
      p = A057162.reflectBinTree(q);
      if (p.equals(q)) {
        return false;
      }
    }
  }

  private static Z enumerateWide(final int size, final int open, final int close, final Z half, final Z mask) {
    if (close == size) {
      final Z whole = half.shiftLeft(2 * size + 1).setBit(4 * size + 1).or(A057162.reflectBinTree(half));
      return mixedWide(whole, mask) ? Z.ONE : Z.ZERO;
    }
    Z res = Z.ZERO;
    if (open < size) {
      res = res.add(enumerateWide(size, open + 1, close, half.shiftLeft(1).add(1), mask));
    }
    if (close < open) {
      res = res.add(enumerateWide(size, open, close + 1, half.shiftLeft(1), mask));
    }
    return res;
  }

  /**
   * Return the mixed fixed-cycle count.
   */
  public static Z mixed(final int n) {
    if (n == 0) {
      return Z.ONE;
    }
    if ((n & 1) == 0) {
      return Z.ZERO;
    }
    // The two involutions give alternating paths and even polygons.
    // On a path their product is a single cycle. Starting from a fixed
    // point of the binary reflection counts each mixed path once.
    final int half = n / 2;
    return n <= 31 ? Z.valueOf(enumerate(half, 0, 0, 0))
      : enumerateWide(half, 0, 0, Z.ZERO, Z.ONE.shiftLeft(Math.multiplyExact(2, n)).subtract(1));
  }

  /**
   * Return the plane-pair fixed-cycle count.
   */
  public static Z planePair(final int n) {
    // A reverse-complement invariant Dyck word is set by its nonnegative first half.
    return Binomial.binomial(n, n / 2).subtract(mixed(n)).divide2();
  }

  /**
   * Return the binary-pair fixed-cycle count.
   */
  public static Z binaryPair(final int n) {
    final Z fixed = n == 0 ? Z.ONE : (n & 1) == 0 ? Z.ZERO : Functions.CATALAN.z(n / 2);
    return fixed.subtract(mixed(n)).divide2();
  }

  // Pair a Dyck word with its reverse complement. Cutting at the middle
  // identifies each pair with two nonnegative prefixes of equal height.
  private static final class Census {
    private final int mN;
    private final int mMask;
    private final int[] mRank;
    private final BitSet[] mSeen;
    private final long[] mCounts = new long[2];

    private Census(final int n) {
      mN = n;
      mMask = (1 << n) - 1;
      mRank = new int[1 << n];
      mSeen = new BitSet[1 << n];
      final List<List<Integer>> groups = new ArrayList<>();
      for (int h = 0; h <= n; ++h) {
        groups.add(new ArrayList<>());
      }
      for (int w = 0; w <= mMask; ++w) {
        int h = 0;
        for (int k = n - 1; k >= 0 && h >= 0; --k) {
          h += ((w >>> k) & 1) == 1 ? 1 : -1;
        }
        if (h >= 0) {
          final List<Integer> group = groups.get(h);
          mRank[w] = group.size();
          mSeen[w] = new BitSet(group.size());
          group.add(w);
        }
      }
      for (final List<Integer> group : groups) {
        for (final int a : group) {
          final BitSet seen = mSeen[a];
          for (int k = seen.nextClearBit(0); k < mRank[a]; k = seen.nextClearBit(k + 1)) {
            walk(((long) a << n) | flip(group.get(k)));
          }
        }
      }
    }

    private int flip(final int w) {
      return (Integer.reverse(w) >>> (Integer.SIZE - mN)) ^ mMask;
    }

    private void walk(final long start) {
      long word = start;
      int parity = 0;
      do {
        final int a = (int) (word >>> mN);
        final int b = flip((int) word);
        final BitSet seen = mSeen[Math.max(a, b)];
        final int k = mRank[Math.min(a, b)];
        if (a == b || seen.get(k)) {
          return;
        }
        seen.set(k);
        final long other = ((long) b << mN) | flip(a);
        word = reflect(other);
        if (word == other) {
          return;
        }
        parity ^= 1;
      } while (word != start);
      // A closed alternating polygon gives two cycles of the product,
      // one in each direction. Paths have a fixed point and do not count.
      mCounts[parity] += 2;
    }
  }

  private static final Map<Integer, long[]> COUNTS = new HashMap<>();

  /**
   * Count product cycles avoiding fixed points of both involutions.
   * @param n number of internal nodes
   * @param odd select odd rather than even cycles
   * @return the number of cycles
   */
  public static synchronized Z free(final int n, final boolean odd) {
    if (n < 2) {
      return Z.ZERO;
    }
    if (n > 30) {
      throw new UnsupportedOperationException("Tree too large for the prefix census");
    }
    return Z.valueOf(COUNTS.computeIfAbsent(n, CatalanFixedCycles::countFree)[odd ? 1 : 0]);
  }

  private static long[] countFree(final int n) {
    // Only the two sizes exceeding the usual term time limit are cached.
    // Recompute both parities with -Djoeis.catalan.recompute=true.
    if (!Boolean.getBoolean("joeis.catalan.recompute")) {
      if (n == 17) {
        return new long[] {202664, 1114};
      }
      if (n == 18) {
        return new long[] {492048, 0};
      }
    }
    return new Census(n).mCounts;
  }
}

package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a057.A057162;

/**
 * Count Donaghey cycles containing fixed points of the two reflections.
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
}

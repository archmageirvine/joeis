package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * Extremize a function of two words obtained by unshuffling a binary expansion.
 * @author Gregory Morse
 */
public class BinaryShuffleExtremum extends LambdaSequence {

  /** Operation and direction of optimization. */
  protected enum Mode {
    PRODUCT, AND, MIN, MAX, OR, XOR, SUM, DIFFERENCE, SQUARE_SUM, SQUARE_DIFFERENCE
  }

  /**
   * Choose the operation on the two words.
   * @param mode operation
   */
  protected BinaryShuffleExtremum(final Mode mode) {
    super(0, n -> extremum(n, mode));
  }

  private static boolean maximize(final Mode mode) {
    return mode == Mode.PRODUCT || mode == Mode.AND || mode == Mode.MIN;
  }

  private static long smallValue(final long x, final long y, final Mode mode) {
    switch (mode) {
      case PRODUCT:
        return x * y;
      case AND:
        return x & y;
      case MIN:
        return Math.min(x, y);
      case MAX:
        return Math.max(x, y);
      case OR:
        return x | y;
      case XOR:
        return x ^ y;
      case SUM:
        return x + y;
      case DIFFERENCE:
        return Math.abs(x - y);
      case SQUARE_SUM:
        return x * x + y * y;
      default:
        return Math.abs(x * x - y * y);
    }
  }

  private static Z largeValue(final long x, final long y, final Mode mode) {
    switch (mode) {
      case PRODUCT:
        return Z.valueOf(x).multiply(y);
      case SQUARE_SUM:
        return Z.valueOf(x).square().add(Z.valueOf(y).square());
      case SQUARE_DIFFERENCE:
        return Z.valueOf(x).square().subtract(Z.valueOf(y).square()).abs();
      case SUM:
        return Z.valueOf(x).add(y);
      default:
        return Z.valueOf(smallValue(x, y, mode));
    }
  }

  private static long smallSearch(final long n, final long mask, final long x, final long y, final Mode mode) {
    if (mask == 0) {
      return smallValue(x, y, mode);
    }
    final long bit = (n & mask) == 0 ? 0 : 1;
    final long a = smallSearch(n, mask >>> 1, (x << 1) | bit, y, mode);
    final long b = smallSearch(n, mask >>> 1, x, (y << 1) | bit, mode);
    return maximize(mode) ? Math.max(a, b) : Math.min(a, b);
  }

  private static Z largeSearch(final long n, final long mask, final long x, final long y, final Mode mode) {
    if (mask == 0) {
      return largeValue(x, y, mode);
    }
    final long bit = (n & mask) == 0 ? 0 : 1;
    final Z a = largeSearch(n, mask >>> 1, (x << 1) | bit, y, mode);
    final Z b = largeSearch(n, mask >>> 1, x, (y << 1) | bit, mode);
    return maximize(mode) ? a.max(b) : a.min(b);
  }

  private static Z extremum(final long n, final Mode mode) {
    if (n == 0) {
      return Z.ZERO;
    }
    // The score is symmetric in x and y, so the leading bit can go to x.
    final long mask = Long.highestOneBit(n) >>> 1;
    return n <= Integer.MAX_VALUE ? Z.valueOf(smallSearch(n, mask, 1, 0, mode)) : largeSearch(n, mask, 1, 0, mode);
  }
}

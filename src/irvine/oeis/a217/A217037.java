package irvine.oeis.a217;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A217037 Van der Waerden numbers w(2;5,n).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A217037 extends LambdaSequence {

  // Search for lower-bound witnesses attaining the upper bounds of
  // Stevens and Shantaram, Kouril and Ahmed respectively (A217037).
  // Start with periodic blocks observed in satisfying assignments.
  private static final String BLOCK5 = "10111010001111011110110100010111000010000100";
  private static final String BLOCK6 = "1110010111101110001000010110010011010000100011101111010011";

  // Only progressions ending at the new point need checking.
  private static boolean valid(final int[] a, final int pos, final int step, final int length, final int n) {
    final int size = a[pos] == 0 ? 5 : n;
    for (int d = 1; d * (size - 1) < length; ++d) {
      int k = 1;
      while (k < size && a[pos + step * d * k] == a[pos]) {
        ++k;
      }
      if (k == size) {
        return false;
      }
    }
    return true;
  }

  private static int extend(final int[] a, final int left, final int right, final boolean prepend, final int n) {
    final int pos = prepend ? left - 1 : right;
    int best = right - left;
    for (int color = 0; color < 2; ++color) {
      a[pos] = color;
      if (valid(a, pos, prepend ? 1 : -1, right - left + 1, n)) {
        best = Math.max(best, prepend ? extend(a, pos, right, false, n) : extend(a, left, pos + 1, n != 5, n));
      }
    }
    return best;
  }

  private static Z compute(final long n) {
    if (n < 5 || n > 7) {
      throw new UnsupportedOperationException("no further terms known");
    }
    final String block = n == 5 ? BLOCK5 : BLOCK6;
    final int period = block.length();
    // For 6 and 7 extend alternately right and left from a central block.
    // The block for 7 is rotated four places and clipped at the right.
    final int length = n == 5 ? period : n == 6 ? 2 * period : 3 * period - 2;
    final int[] a = new int[6 * period];
    for (int k = 0; k < length; ++k) {
      final int j = (k + (n == 7 ? period - 4 : 0)) % period;
      a[period + k] = block.charAt(j) - '0';
      if (!valid(a, period + k, -1, k + 1, (int) n)) {
        throw new IllegalStateException();
      }
    }
    return Z.valueOf(extend(a, period, period + length, false, (int) n) + 1);
  }

  /** Construct the sequence. */
  public A217037() {
    super(5, A217037::compute);
  }
}

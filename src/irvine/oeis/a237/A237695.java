package irvine.oeis.a237;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A237695 Maximum length of a +- 1 sequence of discrepancy n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A237695 extends LambdaSequence {

  // Konev and Lisitsa, arXiv:1402.2184, Theorem 1 excludes length 1161
  // for discrepancy 2. Use the first 900 symbols of Appendix A as a seed.
  private static final int LIMIT = 1161;
  private static final String SEED =
    "-++-+--++-++-+--+--++-+--+--++-+--++-++-+-++--++-+---+-++-+--+--++++--+--++-+--++-++----++"
      +     "-++-+-++--++-+-+---++-+--++-++-+--++-+--+---+-++-+--++-++-+--+--++-++-+--++-+--+++-+-+----"
      +     "+++-+--+--+++---++-++-+--+--+++--+-+-+--+-+++-++-+--+--++-+--++-++-+--+--++--+++---+++-+--"
      +     "-++-+--++--+-+--+-+++-+--++-++-+--++-+--+--++-+--++--+-++-+-+--+-+-++-+--++-+--+--++-+-+-+"
      +     "+-+-+-++---+-+--++++--+---++-+-++-+--++-+--+--++-+--++++--+---+-++++--+--++-++-+--++-+--+-"
      +     "-++-+--++-++-+--++-+--+--++-++-+----+++-+--++--+++---+-++-+--+-++---+-++-++-+--+--++--++++"
      +     "-+--+--+--++++--+--+++---++-++-+--++--+-+--+--++-++-+--+--+-+++-++-+--+--++--+-++-++-+--+-"
      +     "-+--++-++-+--+++---++-+--++-++---+++---++-++----+++--+-++-+--+--++-+--++-++-+-++--++--++--"
      +     "--+++-++--++----++-+++--++---+++----+-+-++-++-++-+-+----+++--++-+--++-++-+--+--+--++-+--++"
      +     "-++-+--++--+-+--+-+-+-++++---+-+-++--+--+-+-+-++-+-+++--+-+--+--+-+++--+-+++---++-+--+--++";

  private static boolean valid(final int[] a, final int k, final int n) {
    for (int d = 1; d <= k; ++d) {
      if (k % d == 0) {
        int sum = 0;
        for (int j = d; j <= k; j += d) {
          sum += a[j];
        }
        if (Math.abs(sum) > n) {
          return false;
        }
      }
    }
    return true;
  }

  private static int search(final int[] a, final int k, final int n) {
    int best = k - 1;
    if (k < LIMIT) {
      for (int sign = 1; sign >= -1; sign -= 2) {
        a[k] = sign;
        if (valid(a, k, n)) {
          best = Math.max(best, search(a, k + 1, n));
          if (best == LIMIT - 1) {
            break;
          }
        }
      }
    }
    return best;
  }

  private static Z maximum(final long n) {
    if (n < 0 || n > 2) {
      throw new UnsupportedOperationException("no further terms known");
    }
    final int[] a = new int[LIMIT];
    if (n < 2) {
      return Z.valueOf(search(a, 1, (int) n));
    }
    for (int k = 1; k <= SEED.length(); ++k) {
      a[k] = SEED.charAt(k - 1) == '+' ? 1 : -1;
      if (!valid(a, k, 2)) {
        throw new IllegalStateException();
      }
    }
    final int length = search(a, SEED.length() + 1, 2);
    if (length + 1 != LIMIT) {
      throw new IllegalStateException();
    }
    return Z.valueOf(length);
  }

  /** Construct the sequence. */
  public A237695() {
    super(0, A237695::maximum);
  }
}

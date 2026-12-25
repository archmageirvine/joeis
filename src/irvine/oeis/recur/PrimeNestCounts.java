package irvine.oeis.recur;

import irvine.math.z.Z;

/**
 * Representation counts for repeated affine steps 1 + p*x with distinct primes.
 * @author Gregory Morse
 */
public final class PrimeNestCounts {

  private final int[] mUsed = new int[Integer.SIZE];
  private int[] mSmallest = new int[2];

  private void prepare(final int n) {
    if (n >= mSmallest.length) {
      final int size = Math.max(32, Math.multiplyExact(2, Integer.highestOneBit(n)));
      mSmallest = new int[size];
      for (int p = 2; p <= (size - 1) / p; ++p) {
        if (mSmallest[p] == 0) {
          for (int j = p * p; j < size; j += p) {
            if (mSmallest[j] == 0) {
              mSmallest[j] = p;
            }
          }
        }
      }
    }
  }

  private int count(final int n, final int depth) {
    if (n == 1) {
      return 1;
    }
    int total = 0;
    int remaining = n - 1;
    while (remaining > 1) {
      final int p = mSmallest[remaining] == 0 ? remaining : mSmallest[remaining];
      int i = 0;
      while (i < depth && mUsed[i] != p) {
        ++i;
      }
      if (i == depth) {
        mUsed[depth] = p;
        total = Math.addExact(total, count((n - 1) / p, depth + 1));
      }
      do {
        remaining /= p;
      } while (remaining % p == 0);
    }
    return total;
  }

  /**
   * Count representations of a positive integer.
   * @param n integer being represented
   * @return the number of ordered distinct-prime chains
   */
  public Z count(final long n) {
    final int m = Math.toIntExact(n);
    if (m < 1) {
      return Z.ZERO;
    }
    prepare(m);
    return Z.valueOf(count(m, 0));
  }
}

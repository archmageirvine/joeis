package irvine.oeis.a256;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence2;
import irvine.oeis.a002.A002804;

/**
 * A256979 Numbers n*(1,i) for i = 2,3,4,... arising from a computer study of a generalized Waring's problem.
 * @author Georg Fischer
 */
public class A256979 extends Sequence2 {

  private final A002804 mWaring = new A002804();
  private int mK = 1;

  /** Construct the sequence. */
  public A256979() {
    mWaring.next(); // Start with squares.
  }

  // Take summands in nonincreasing order. A fourth power is 0 or 1 modulo 16.
  private boolean represents(final long[] powers, final int max, final long n, final int parts) {
    if (n < parts || (mK == 4 && n % 16 > parts)) {
      return false;
    }
    for (int i = max; i >= 0 && powers[i] * parts >= n; --i) {
      if (powers[i] <= n - parts + 1 && (parts == 1 || represents(powers, i, n - powers[i], parts - 1))) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    if (mK >= 4) {
      throw new UnsupportedOperationException("No further thresholds specified");
    }
    ++mK;
    // Zenkin's thresholds for k = 2, 3, 4. Search for the least integer
    // representable with each of d, ..., d + g(k) - 1 positive kth powers.
    // See Benfield and Lippard, arXiv:2404.08193, Table 1 and Theorem 2.1.
    final int d = mK == 2 ? 1 : 2;
    final int end = d + mWaring.next().intValueExact();
    for (int size = 8; ; size = Math.multiplyExact(size, 2)) {
      final long[] powers = new long[size];
      final TreeSet<Long> candidates = new TreeSet<>();
      for (int i = 0; i < size; ++i) {
        powers[i] = Z.valueOf(i + 1).pow(mK).longValueExact();
      }
      final long limit = powers[size - 1];
      for (int i = 0; i < size; ++i) {
        if (d == 1) {
          candidates.add(powers[i]);
        } else {
          for (int j = 0; j <= i && powers[i] + powers[j] <= limit; ++j) {
            candidates.add(powers[i] + powers[j]);
          }
        }
      }
      for (final long n : candidates) {
        int parts = d + 1;
        while (parts < end && represents(powers, size - 1, n, parts)) {
          ++parts;
        }
        if (parts == end) {
          return Z.valueOf(n);
        }
      }
    }
  }
}

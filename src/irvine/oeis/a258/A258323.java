package irvine.oeis.a258;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.DirectArray;

/**
 * A258323 Sum T(n,k) over all partitions lambda of n into k distinct parts of Product_{i:lambda} prime(i); triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=A003056(n), read by rows.
 * @author Gregory Morse
 */
public class A258323 extends Sequence0 implements DirectArray {

  private final int mMaxParts;
  private Z[][] mTerms;
  private int mN = 0;
  private int mK = -1;

  /** Construct the sequence. */
  public A258323() {
    this(Integer.MAX_VALUE);
  }

  A258323(final int maxParts) {
    mMaxParts = maxParts;
  }

  private static int parts(final int sum) {
    return (Functions.SQRT.i(8L * sum + 1) - 1) / 2;
  }

  private static int triangular(final int n) {
    return (int) ((long) n * (n + 1) / 2);
  }

  private void rebuild(final int limit) {
    final int max = Math.min(mMaxParts, parts(limit - 1));
    mTerms = new Z[max + 1][limit];
    mTerms[0][0] = Z.ONE;
    for (int p = 1; p < limit; ++p) {
      final Z weight = Functions.PRIME.z(p);
      // Multiplying by 1 + prime(p) x^p y; descending k uses each part at most once.
      for (int k = Math.min(max, p); k > 0; --k) {
        final Z[] lower = mTerms[k - 1];
        final Z[] upper = mTerms[k];
        final int top = (int) Math.min(limit - 1L, (long) k * p - triangular(k - 1));
        for (int n = p + triangular(k - 1); n <= top; ++n) {
          final Z count = lower[n - p];
          if (count != null) {
            final Z weighted = count.multiply(weight);
            upper[n] = upper[n] == null ? weighted : upper[n].add(weighted);
          }
        }
      }
    }
  }

  @Override
  public Z a(final long n, final long k) {
    if (n < 0 || k < 0 || k > mMaxParts || k > parts(Math.toIntExact(n))) {
      return Z.ZERO;
    }
    final int index = Math.toIntExact(n);
    if (mTerms == null || index >= mTerms[0].length) {
      int limit = mTerms == null ? 16 : mTerms[0].length;
      while (index >= limit) {
        limit = Math.multiplyExact(limit, 2);
      }
      rebuild(limit);
    }
    final Z count = mTerms[(int) k][index];
    return count == null ? Z.ZERO : count;
  }

  @Override
  public Z next() {
    if (++mK > parts(mN)) {
      ++mN;
      mK = 0;
    }
    return a(mN, mK);
  }
}

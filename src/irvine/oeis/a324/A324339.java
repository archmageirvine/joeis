package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a005.A005940;

/**
 * A324339 a(n) = A246707(A005940(1+n)), where A005940 is the Doudna sequence, and A246707 is the expansion of phi(-q) * phi(-q^2) * phi(-q^3) * phi(-q^6) in powers of q.
 * @author Gregory Morse
 */
public class A324339 extends Sequence0 {

  private final A005940 mDoudna = new A005940();
  private int[] mCounts = new int[0];

  // Coefficients of phi(-q) phi(-q^3), including both signs of each nonzero root.
  private void expand(final int n) {
    mCounts = new int[Math.max(Math.addExact(n, 1), Math.multiplyExact(2, mCounts.length))];
    for (long j = 0; 3 * j * j < mCounts.length; ++j) {
      final long shift = 3 * j * j;
      for (long i = 0; i * i + shift < mCounts.length; ++i) {
        final int weight = (i == 0 ? 1 : 2) * (j == 0 ? 1 : 2);
        mCounts[(int) (i * i + shift)] += ((i + j) & 1) == 0 ? weight : -weight;
      }
    }
  }

  @Override
  public Z next() {
    final int n = mDoudna.next().intValueExact();
    if (n >= mCounts.length) {
      expand(n);
    }
    long sum = 0;
    for (int k = 0; k <= n / 2; ++k) {
      sum += (long) mCounts[k] * mCounts[n - 2 * k];
    }
    return Z.valueOf(sum);
  }
}

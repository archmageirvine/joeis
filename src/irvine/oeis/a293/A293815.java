package irvine.oeis.a293;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000085;

/**
 * A293815 Number T(n,k) of sets of exactly k nonempty words with a total of n letters over n-ary alphabet such that within each prefix of a word every letter of the alphabet is at least as frequent as the subsequent alphabet letter; triangle T(n,k), n&gt;=0, read by rows.
 * @author Gregory Morse
 */
public class A293815 extends Sequence0 {

  private final DirectSequence mWords = DirectSequence.forceCreate(0, new A000085());
  private final MemoryFunctionInt2<Z> mCounts = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (k == 0) {
        return n == 0 ? Z.ONE : Z.ZERO;
      }
      if (n < k) {
        return Z.ZERO;
      }
      // Newton's identities for elementary symmetric functions, graded by total length.
      Z sum = Z.ZERO;
      for (int j = 1; j <= k; ++j) {
        for (int l = 1; j * l <= n - k + j; ++l) {
          final Z term = mWords.a(l).multiply(get(n - j * l, k - j));
          sum = (j & 1) == 1 ? sum.add(term) : sum.subtract(term);
        }
      }
      return sum.divide(k);
    }
  };
  private int mN = -1;
  private int mK = 0;
  private int mMax = -1;

  Z count(final int n, final int k) {
    return mCounts.get(n, k);
  }

  @Override
  public Z next() {
    if (++mK > mMax) {
      ++mN;
      mK = 0;
      mMax = 0;
      // The row stops at the maximum number of distinct words that fit;
      // take the shortest available words first.
      int remaining = mN;
      for (int l = 1; l <= remaining; ++l) {
        final int used = mWords.a(l).min(Z.valueOf(remaining / l)).intValueExact();
        remaining -= used * l;
        mMax += used;
      }
    }
    return count(mN, mK);
  }
}

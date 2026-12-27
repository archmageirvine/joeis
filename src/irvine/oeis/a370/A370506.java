package irvine.oeis.a370;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;
import irvine.util.Permutation;

/**
 * A370506 T(n,k) is the number permutations p of [n] that are j-dist-increasing for exactly k distinct values j in [n], where p is j-dist-increasing if j&gt;=0 and p(i)&lt;p(i+j) for all i in [n-j]; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A370506 extends Triangle {

  private final boolean mLeast;

  protected A370506(final boolean least) {
    super(0);
    mLeast = least;
  }

  private int statistic(final int[] p) {
    int count = 0;
    outer:
    for (int d = 1; d <= p.length; ++d) {
      for (int i = d; i < p.length; ++i) {
        if (p[i - d] > p[i]) {
          continue outer;
        }
      }
      if (mLeast) {
        return d;
      }
      ++count;
    }
    return count;
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0) {
      java.util.Arrays.fill(mLastRow, Z.ZERO);
      final Permutation perm = new Permutation(n);
      int[] p;
      while ((p = perm.next()) != null) {
        final int t = statistic(p);
        mLastRow[t] = mLastRow[t].add(1);
      }
    }
    return mLastRow[k];
  }

  /** Construct the sequence. */
  public A370506() {
    this(false);
  }
}

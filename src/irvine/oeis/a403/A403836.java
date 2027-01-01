package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.Sequence3;

/**
 * A403836 a(n) is the minimum number of marks at integer positions on a ruler of length n, including 0 and n, such that every integer distance from 1 to n is measurable both before and after erasing any one interior mark.
 * @author Sean A. Irvine
 */
public class A403836 extends Sequence3 {

  private int mN = 2;
  private int[] mT;

  /**
   * Test whether a candidate set satisfies the condition.
   * @param n current argument
   * @param k number of selected interior points
   * @return true if the candidate works
   */
  private boolean isOk(final int n, final int k) {
    final int[] s = new int[k + 2];
    s[0] = 0;
    System.arraycopy(mT, 0, s, 1, k);
    s[k + 1] = n;

    // Test removal of each selected interior point.
    for (int d = 1; d <= k; ++d) {
      final boolean[] differences = new boolean[n + 1];
      for (int i = 0; i < s.length; ++i) {
        if (i == d) {
          continue;
        }
        for (int j = 0; j < i; ++j) {
          if (j != d) {
            differences[s[i] - s[j]] = true;
          }
        }
      }

      // Every difference 1,...,n must occur.
      for (int v = 1; v <= n; ++v) {
        if (!differences[v]) {
          return false;
        }
      }
    }
    return true;
  }

  /**
   * Generate combinations in lexicographic order.
   * @param n current argument
   * @param k combination size
   * @param depth current recursion depth
   * @param start smallest allowed next element
   * @return true if a suitable combination was found
   */
  private boolean search(final int n, final int k, final int depth, final int start) {
    if (depth == k) {
      return isOk(n, k);
    }
    for (int v = start; v <= n - (k - depth); ++v) {
      mT[depth] = v;
      if (search(n, k, depth + 1, v + 1)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    ++mN;
    mT = new int[mN];
    for (int k = 1; k < mN; ++k) {
      if (search(mN, k, 0, 1)) {
        return Z.valueOf(k + 2);
      }
    }
    throw new RuntimeException("No solution for n=" + mN);
  }
}

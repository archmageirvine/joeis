package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Counts rooted trees in which the non-leaf branches at a vertex are identical.
 * @author Gregory Morse
 */
public class EqualBranchTrees extends Sequence1 {
  private final int mMode;
  private final List<Z> mTerms = new ArrayList<>(List.of(Z.ZERO));

  /**
   * Select the constraint on the child count.
   * @param mode 0 for unrestricted, 1 for series reduced, 2 for semi-binary, 3 for semi-lone-child avoiding
   */
  protected EqualBranchTrees(final int mode) {
    mMode = mode;
  }

  @Override
  public Z next() {
    final int n = mTerms.size();
    final Z value;
    if (n == 1) {
      value = Z.ONE;
    } else if (n == 2) {
      value = mMode == 1 ? Z.ZERO : Z.ONE;
    } else if (mMode == 2) {
      value = n == 3 ? Z.TWO : mTerms.get(n - 1).add(mTerms.get(n - 2)).add((n & 1) == 0 ? Z.ZERO : mTerms.get(n / 2));
    } else if (n == 3 && mMode != 0) {
      value = Z.ONE;
    } else {
      final int m = n - 1;
      Z count = mTerms.get(m);
      // The floor((n-1)/j) weights gain one precisely at divisors of n-1.
      count = count.add(mTerms.get(mMode == 0 ? m : m - 1));
      for (int d = 2; d <= m / d; ++d) {
        if (m % d == 0) {
          count = count.add(mTerms.get(d));
          if (d != m / d) {
            count = count.add(mTerms.get(m / d));
          }
        }
      }
      value = count;
    }
    mTerms.add(value);
    return value;
  }
}

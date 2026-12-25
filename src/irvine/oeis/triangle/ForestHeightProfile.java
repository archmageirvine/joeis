package irvine.oeis.triangle;

import irvine.math.MemoryFunctionInt2;
import irvine.math.MemoryFunctionInt3;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Counts rooted forests by vertex count, maximum height and number of components.
 * @author Gregory Morse
 */
public class ForestHeightProfile extends Sequence0 {
  /** Type of trees in the forest. */
  public enum Mode {
    /** Arbitrarily rooted labeled trees. */
    LABELED,
    /** Labeled trees rooted at the minimum label. */
    MINIMUM_ROOT,
    /** A multiset of unlabeled rooted trees. */
    UNLABELED,
    /** A set of unlabeled rooted identity trees. */
    IDENTITY
  }

  private final Mode mMode;
  private int mN = 0;
  private int mHeight = 0;
  private int mComponents = -1;
  private final MemoryFunctionInt2<Z> mTrees = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int h) {
      if (h == 0) {
        return n == 1 ? Z.ONE : Z.ZERO;
      }
      Z total = Z.ZERO;
      for (int j = 0; j < n; ++j) {
        total = total.add(bounded(n - 1, h - 1, j));
      }
      return mMode == Mode.LABELED ? total.multiply(n) : total;
    }
  };
  private final MemoryFunctionInt3<Z> mForests = new MemoryFunctionInt3<>() {
    @Override
    protected Z compute(final int n, final int h, final int k) {
      Z total = Z.ZERO;
      if (mMode == Mode.LABELED || mMode == Mode.MINIMUM_ROOT) {
        // Choose the labels in the component containing the least label.
        for (int j = 1; j <= n - k + 1; ++j) {
          total = total.add(Binomial.binomial(n - 1, j - 1).multiply(tree(j, h)).multiply(bounded(n - j, h, k - 1)));
        }
        return total;
      }
      // Logarithmic derivative in the component marker: multiset or set.
      for (int d = 1; d <= k; ++d) {
        final int sign = mMode == Mode.IDENTITY && (d & 1) == 0 ? -1 : 1;
        for (int j = 1; j <= (n - k + d) / d; ++j) {
          final Z count = tree(j, h).multiply(bounded(n - d * j, h, k - d));
          total = sign == 1 ? total.add(count) : total.subtract(count);
        }
      }
      return total.divide(k);
    }
  };

  /**
   * Choose the tree and forest convention.
   * @param mode type of rooted forest
   */
  public ForestHeightProfile(final Mode mode) {
    mMode = mode;
  }

  private Z tree(final int n, final int h) {
    return mTrees.get(n, Math.min(h, n - 1));
  }

  private Z bounded(final int n, final int h, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    if (n < k || h < 0) {
      return Z.ZERO;
    }
    return mForests.get(n, Math.min(h, n - k), k);
  }

  /**
   * Count forests of the specified maximum height and component count.
   * @param n number of vertices
   * @param h maximum height
   * @param k number of trees
   * @return the count
   */
  public Z exact(final int n, final int h, final int k) {
    final Z count = bounded(n, h, k);
    return h == 0 ? count : count.subtract(bounded(n, h - 1, k));
  }

  @Override
  public Z next() {
    if (++mComponents > mN - mHeight) {
      mComponents = 0;
      if (++mHeight > mN) {
        mHeight = 0;
        ++mN;
      }
    }
    return exact(mN, mHeight, mComponents);
  }
}

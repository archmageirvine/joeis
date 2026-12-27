package irvine.oeis.tree;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a319.A319539;

/**
 * Unordered trees with named leaf colors, counted by size and palette size.
 * @author Gregory Morse
 */
public final class NamedLeafTreeCounts {

  /** Counting conventions for rooted and free trees. */
  public enum Mode {
    /** Series-reduced rooted trees counted by leaves. */
    ROOTED,
    /** Series-reduced rooted trees with pairwise distinct branches. */
    IDENTITY,
    /** Series-reduced rooted trees counted by vertices. */
    VERTICES,
    /** Homeomorphically irreducible free trees counted by leaves. */
    FREE,
    /** Free trees with each non-leaf vertex of degree three. */
    CUBIC
  }

  private final List<Rooted> mByColors = new ArrayList<>();
  private final Mode mMode;
  private final A319539 mBinary = new A319539();

  /**
   * Choose the tree family.
   * @param mode counting convention
   */
  public NamedLeafTreeCounts(final Mode mode) {
    mMode = mode;
  }

  private final class Rooted {
    private final List<Z> mTrees = new ArrayList<>();
    private final List<Z> mForests = new ArrayList<>();
    private final List<Z> mLogarithmic = new ArrayList<>();

    Rooted(final int colors) {
      final Z c = Z.valueOf(colors);
      mTrees.add(Z.ZERO);
      mTrees.add(c);
      mForests.add(Z.ONE);
      mForests.add(c);
      mLogarithmic.add(Z.ZERO);
      mLogarithmic.add(c);
    }

    private void advance() {
      final int n = mTrees.size();
      // The forest series is the Euler transform of the rooted tree series.
      // Separate the unknown tree count from the last logarithmic coefficient.
      Z proper = Z.ZERO;
      for (int d = 1; d <= n / 2; ++d) {
        if (n % d == 0) {
          // For distinct branches log(1 + x^d) alternates with the repetition count.
          proper = proper.signedAdd(mMode != Mode.IDENTITY || ((n / d) & 1) != 0, mTrees.get(d).multiply(d));
        }
      }
      Z derivative = Z.ZERO;
      for (int j = 1; j < n; ++j) {
        derivative = derivative.add(mLogarithmic.get(j).multiply(mForests.get(n - j)));
      }
      final Z trees;
      final Z forests;
      if (mMode == Mode.VERTICES) {
        trees = mForests.get(n - 1).subtract(mTrees.get(n - 1));
        forests = derivative.add(proper).add(trees.multiply(n)).divide(n);
      } else {
        trees = derivative.add(proper).divide(n);
        forests = trees.multiply2();
      }
      mTrees.add(trees);
      mForests.add(forests);
      mLogarithmic.add(proper.add(trees.multiply(n)));
    }

    private Z get(final int n) {
      while (n >= mTrees.size()) {
        advance();
      }
      return mTrees.get(n);
    }
  }

  /**
   * Count trees colored from a palette of the given size.
   * @param n tree size
   * @param colors palette size
   * @return the number of trees
   */
  public Z any(final int n, final int colors) {
    if (n == 0) {
      return mMode == Mode.FREE || mMode == Mode.CUBIC ? Z.ONE : Z.ZERO;
    }
    if (colors == 0) {
      return Z.ZERO;
    }
    if (mMode == Mode.CUBIC) {
      Z difference = n % 3 == 0 ? mBinary.matrixElement(n / 3, colors) : Z.ZERO;
      for (int i = 1; i < n - 1; ++i) {
        final Z a = mBinary.matrixElement(i, colors);
        for (int j = 1; j < n - i; ++j) {
          final Z product = a.multiply(mBinary.matrixElement(j, colors)).multiply(mBinary.matrixElement(n - i - j, colors));
          difference = difference.subtract(product);
        }
      }
      return mBinary.matrixElement(n, colors).add(difference.divide(3));
    }
    while (mByColors.size() <= colors) {
      mByColors.add(new Rooted(mByColors.size()));
    }
    final Rooted rooted = mByColors.get(colors);
    final Z r = rooted.get(n);
    if (mMode == Mode.FREE) {
      Z sum = r.add(rooted.get(n - 1).multiply(colors));
      for (int j = 1; j < n; ++j) {
        sum = sum.subtract(rooted.get(j).multiply(rooted.get(n - j)));
      }
      return sum;
    }
    return r;
  }

  /**
   * Count trees using every color in the palette.
   * @param n tree size
   * @param colors number of colors used
   * @return the number of trees
   */
  public Z exact(final int n, final int colors) {
    Z sum = Z.ZERO;
    for (int k = 0; k <= colors; ++k) {
      final Z term = Binomial.binomial(colors, k).multiply(any(n, k));
      sum = sum.signedAdd(((colors - k) & 1) == 0, term);
    }
    return sum;
  }

  /**
   * Sum over all initial intervals of the color palette used by a tree.
   * @param n tree size
   * @param weighted whether each tree contributes the number of colors used
   * @return the sum over the possible numbers of colors used
   */
  public Z sum(final int n, final boolean weighted) {
    final int max = mMode == Mode.VERTICES ? Math.max(1, n - 1) : n;
    Z sum = Z.ZERO;
    for (int k = 1; k <= max; ++k) {
      final Z term = exact(n, k);
      sum = sum.add(weighted ? term.multiply(k) : term);
    }
    return sum;
  }
}

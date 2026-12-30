package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntUnaryOperator;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Plane trees by edges and occurrences of a local vertex statistic.
 * @author Gregory Morse
 */
public abstract class MarkedPlaneTreeRows extends BoundedLambdaTable {

  /** Marking convention. */
  public enum Mark {
    /** All children are leaves, with at least one child. */
    STAR,
    /** Two children, both leaves. */
    CHERRY,
    /** Two children, both leaves, in a unary-binary tree. */
    BINARY_CHERRY,
    /** Edges joining two binary nodes in a unary-binary tree. */
    BINARY_PAIR,
    /** Non-leaf vertices with no leaf children. */
    PROTECTED
  }

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  /**
   * Construct the triangle.
   * @param first starting row and offset
   * @param column starting column
   * @param bound last column
   * @param mark statistic
   */
  protected MarkedPlaneTreeRows(final int first, final int column, final IntUnaryOperator bound, final Mark mark) {
    super(first, first, 1, column, bound, new Engine(mark)::term);
  }

  private static final class Engine {
    private final Mark mMark;
    private final List<Polynomial<Z>> mTrees = new ArrayList<>();
    private final List<Polynomial<Z>> mForest = new ArrayList<>();
    private final List<Polynomial<Z>> mNonleaf = new ArrayList<>();

    private Engine(final Mark mark) {
      mMark = mark;
      mTrees.add(RING.one());
      mForest.add(RING.one());
      mNonleaf.add(RING.one());
    }

    private Polynomial<Z> product(final int n, final List<Polynomial<Z>> left, final List<Polynomial<Z>> right, final int start) {
      Polynomial<Z> sum = RING.zero();
      for (int j = start; j <= n; ++j) {
        sum = RING.add(sum, RING.multiply(left.get(j), right.get(n - j)));
      }
      return sum;
    }

    private void step() {
      final int n = mTrees.size();
      if (mMark == Mark.BINARY_PAIR || mMark == Mark.BINARY_CHERRY) {
        final Polynomial<Z> unary = mTrees.get(n - 1);
        final Polynomial<Z> binary = product(n - 2, mForest, mForest, 0);
        // A binary subtree contributes one extra mark when attached to a binary parent.
        final Polynomial<Z> tree = RING.add(unary, mMark == Mark.BINARY_CHERRY && n == 2 ? binary.shift(1) : binary);
        mTrees.add(tree);
        mForest.add(mMark == Mark.BINARY_PAIR ? RING.add(unary, binary.shift(1)) : tree);
      } else {
        final Polynomial<Z> forest = product(n - 1, mTrees, mForest, 0);
        mForest.add(forest);
        final Polynomial<Z> marked;
        if (mMark == Mark.PROTECTED) {
          marked = product(n - 1, mTrees, mNonleaf, 1);
          mNonleaf.add(marked);
        } else {
          marked = mMark == Mark.STAR || n == 2 ? RING.one() : RING.zero();
        }
        mTrees.add(RING.add(RING.subtract(forest, marked), marked.shift(1)));
      }
    }

    private Z term(final int n, final int k) {
      while (mTrees.size() <= n) {
        step();
      }
      return mTrees.get(n).coeff(k);
    }
  }
}

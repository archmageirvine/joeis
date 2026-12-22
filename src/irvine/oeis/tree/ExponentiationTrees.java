package irvine.oeis.tree;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.function.IntConsumer;

import irvine.math.z.Z;

/**
 * Derivatives at 1 of the functions represented by the rooted trees of A215703.
 * @author Gregory Morse
 */
public final class ExponentiationTrees {
  private static final class Node {
    private final int[] mChildren;
    private Z[] mDerivatives;

    private Node(final int[] children) {
      mChildren = children;
    }
  }

  private final List<Node> mTrees = new ArrayList<>();
  private final List<Integer> mEnd = new ArrayList<>();
  private final List<Z[]> mBinomial = new ArrayList<>();
  private final List<Z> mLog = new ArrayList<>();

  /** Construct the rooted tree enumeration. */
  public ExponentiationTrees() {
    mTrees.add(new Node(new int[0]));
    mEnd.add(0);
    mEnd.add(1);
    mBinomial.add(new Z[] {Z.ONE});
    mLog.add(Z.ZERO);
    mLog.add(Z.ONE);
  }

  private void forests(final int remaining, final int size, final int[] children, final int used, final IntConsumer emit) {
    if (size <= 1) {
      Arrays.fill(children, used, used + remaining, 0);
      emit.accept(used + remaining);
    } else {
      // The tables order by multiplicity, then smaller forests, then
      // multisets of children of the current size.
      for (int count = 0; count <= remaining / size; ++count) {
        final int multiplicity = count;
        final int rest = remaining - count * size;
        forests(rest, Math.min(rest, size - 1), children, used,
          end -> choices(size, multiplicity, mEnd.get(size - 1), children, end, emit));
      }
    }
  }

  private void choices(final int size, final int count, final int lo, final int[] children, final int used, final IntConsumer emit) {
    if (count == 0) {
      emit.accept(used);
    } else {
      for (int k = lo; k < mEnd.get(size); ++k) {
        children[used] = k;
        choices(size, count - 1, k, children, used + 1, emit);
      }
    }
  }

  private void extend() {
    final int forestSize = mEnd.size() - 1;
    final int[] children = new int[forestSize];
    forests(forestSize, forestSize, children, 0, end -> mTrees.add(new Node(Arrays.copyOf(children, end))));
    mEnd.add(mTrees.size());
  }

  private void coefficients(final int degree) {
    while (mLog.size() <= degree) {
      final int k = mLog.size() - 1;
      mLog.add(mLog.get(k).multiply(-k));
    }
    while (mBinomial.size() <= degree) {
      final int n = mBinomial.size();
      final Z[] row = new Z[n + 1];
      row[0] = Z.ONE;
      row[n] = Z.ONE;
      final Z[] previous = mBinomial.get(n - 1);
      for (int k = 1; k < n; ++k) {
        row[k] = previous[k - 1].add(previous[k]);
      }
      mBinomial.add(row);
    }
  }

  private Z[] evaluate(final int id, final int degree, final boolean save) {
    final Node tree = mTrees.get(id);
    if (tree.mDerivatives != null && tree.mDerivatives.length > degree) {
      return tree.mDerivatives;
    }
    final int precision = save && tree.mDerivatives != null
      ? degree + Math.min(16, degree / 4) : degree;
    final Z[] f = new Z[precision + 1];
    f[0] = Z.ONE;
    if (id == 0) {
      // The one-vertex tree is just 1+x in the shifted variable.
      if (precision > 0) {
        f[1] = Z.ONE;
        Arrays.fill(f, 2, f.length, Z.ZERO);
      }
    } else {
      coefficients(precision);
      final Z[] product = Arrays.copyOf(evaluate(tree.mChildren[0], precision, true), precision + 1);
      for (int c = 1; c < tree.mChildren.length; ++c) {
        final Z[] child = evaluate(tree.mChildren[c], precision, true);
        for (int n = precision; n >= 1; --n) {
          final Z[] row = mBinomial.get(n);
          Z sum = product[n];
          for (int k = 1; k <= n; ++k) {
            if (!child[k].isZero() && !product[n - k].isZero()) {
              sum = sum.add(row[k].multiply(child[k]).multiply(product[n - k]));
            }
          }
          product[n] = sum;
        }
      }
      // Rescale Taylor coefficients by n! throughout. If h is log(1+x)
      // times the product of the child functions, then f' = f*h'.
      final Z[] log = new Z[precision + 1];
      for (int n = 1; n <= precision; ++n) {
        final Z[] row = mBinomial.get(n);
        Z h = mLog.get(n);
        for (int k = 1; k < n; ++k) {
          if (!product[k].isZero()) {
            h = h.add(row[k].multiply(product[k]).multiply(mLog.get(n - k)));
          }
        }
        log[n] = h;
        final Z[] expRow = mBinomial.get(n - 1);
        Z term = h;
        for (int k = 1; k < n; ++k) {
          if (!log[n - k].isZero() && !f[k].isZero()) {
            term = term.add(expRow[k].multiply(f[k]).multiply(log[n - k]));
          }
        }
        f[n] = term;
      }
    }
    if (save) {
      tree.mDerivatives = f;
    }
    return f;
  }

  /**
   * Compute the specified derivative of a numbered function.
   * @param order derivative order
   * @param k 1-based position in the tree enumeration
   * @return the derivative at 1
   */
  public Z derivative(final int order, final int k) {
    while (mTrees.size() < k) {
      extend();
    }
    return order < 2 ? Z.ONE : evaluate(k - 1, order, true)[order];
  }

  /**
   * Generate a fixed derivative across all the trees.
   * @param order derivative order
   * @return indexed row of the derivative array
   */
  public Function<Long, Z> row(final int order) {
    return k -> derivative(order, Math.toIntExact(k));
  }

  /**
   * Count distinct derivative values for the trees of a given size.
   * @param order derivative order
   * @param size number of vertices
   * @return number of distinct values
   */
  public Z distinct(final int order, final int size) {
    while (mEnd.size() <= size) {
      extend();
    }
    final Set<Z> values = new HashSet<>();
    for (int id = mEnd.get(size - 1); id < mEnd.get(size); ++id) {
      values.add(evaluate(id, order, false)[order]);
    }
    return Z.valueOf(values.size());
  }
}

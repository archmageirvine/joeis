package irvine.oeis.transform;

import java.util.function.IntUnaryOperator;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * Arrangements of objects of distinct sizes with a choice of colors at each size.
 * @author Gregory Morse
 */
public abstract class DistinctSizeTransform extends Sequence0 implements DirectSequence {

  /** Symmetries of the arrangement. */
  protected enum Order { LINEAR, REVERSIBLE, CYCLIC, BRACELET }

  private final Order mOrder;
  private final IntUnaryOperator mColors;
  private Z[] mCounts = {Z.ONE};
  private int mN = -1;

  /**
   * Construct the transform.
   * @param order symmetries
   * @param colors number of colors at each size
   */
  protected DistinctSizeTransform(final Order order, final IntUnaryOperator colors) {
    mOrder = order;
    mColors = colors;
  }

  private void expand(final int limit) {
    final Z[][] p = new Z[Functions.TRINV.i(limit) + 1][limit + 1];
    // Multiply the factors (1 + colors(k) y x^k) in descending size order.
    // The smallest sum using j distinct sizes at least k is jk + binomial(j, 2).
    for (int k = limit; k >= 1; --k) {
      final int colors = mColors.applyAsInt(k);
      for (int j = Math.min(limit / k, p.length - 1); j >= 2; --j) {
        final int min = j * k + j * (j - 1) / 2;
        for (int n = min; n <= limit; ++n) {
          final Z term = p[j - 1][n - k].multiply(colors);
          p[j][n] = p[j][n] == null ? term : p[j][n].add(term);
        }
      }
      p[1][k] = Z.valueOf(colors);
    }
    final Z[] counts = p[1];
    counts[0] = Z.ONE;
    Z factorial = Z.ONE;
    for (int j = 2; j < p.length; ++j) {
      factorial = factorial.multiply(j);
      final Z weight;
      if (mOrder == Order.LINEAR) {
        weight = factorial;
      } else if (mOrder == Order.REVERSIBLE) {
        weight = factorial.divide2();
      } else if (mOrder == Order.CYCLIC) {
        weight = factorial.divide(j);
      } else {
        weight = j == 2 ? Z.ONE : factorial.divide(2L * j);
      }
      for (int n = j * (j + 1) / 2; n <= limit; ++n) {
        counts[n] = counts[n].add(p[j][n].multiply(weight));
      }
    }
    mCounts = counts;
  }

  @Override
  public Z a(final long n) {
    final int index = Math.toIntExact(n);
    if (index >= mCounts.length) {
      expand(Math.max(index, 2 * mCounts.length - 1));
    }
    return mCounts[index];
  }

  @Override
  public Z a(final Z n) {
    return a(n.intValueExact());
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}

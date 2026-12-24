package irvine.oeis.a403;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403020 Sum, over all unlabeled unrooted trees on n vertices, of the minimum distance between a center and a centroid of the tree.
 * @author Sean A. Irvine
 */
public class A403020 extends Sequence1 {

  // After Taifeng Yi

  // B[h][s] = rooted trees of order s and height <= h.
  private final List<List<Z>> mBounded = new ArrayList<>();
  private int mN = 0;

  private void ensureHeight(final int height, final int n) {
    while (mBounded.size() <= height) {
      mBounded.add(new ArrayList<>());
    }
    // Extend each height row to order n.
    for (int h = 0; h <= height; ++h) {
      final List<Z> row = mBounded.get(h);
      if (row.isEmpty()) {
        row.add(Z.ZERO);
        row.add(h == 0 ? Z.ONE : Z.ZERO);
      }
      if (row.size() > n) {
        continue;
      }
      if (h == 0) {
        while (row.size() <= n) {
          row.add(Z.ZERO);
        }
        continue;
      }
      final List<Z> previous = mBounded.get(h - 1);
      final List<Z> divisorSums = new ArrayList<>();
      for (int i = 0; i <= n; ++i) {
        divisorSums.add(Z.ZERO);
      }
      for (int size = 1; size <= n; ++size) {
        final Z weight = previous.get(size).multiply(size);
        for (int multiple = size; multiple <= n; multiple += size) {
          divisorSums.set(multiple, divisorSums.get(multiple).add(weight));
        }
      }
      final List<Z> forest = new ArrayList<>();
      forest.add(Z.ONE);
      for (int degree = 1; degree < n; ++degree) {
        Z numerator = Z.ZERO;
        for (int k = 1; k <= degree; ++k) {
          numerator = numerator.add(divisorSums.get(k).multiply(forest.get(degree - k)));
        }
        forest.add(numerator.divide(degree));
      }
      row.clear();
      row.add(Z.ZERO);
      for (int s = 1; s <= n; ++s) {
        row.add(forest.get(s - 1));
      }
    }
  }

  @Override
  public Z next() {
    if (++mN < 3) {
      return Z.ZERO;
    }
    ensureHeight(mN - 1, mN);
    Z total = Z.ZERO;
    for (int small = 3; small <= (mN - 1) / 2; ++small) {
      for (int height = 2; height < small; ++height) {
        final List<Z> current = mBounded.get(height);
        final List<Z> previous = mBounded.get(height - 1);
        final Z exact = current.get(small).subtract(previous.get(small));
        if (!exact.isZero()) {
          final int large = mN - small;
          total = total.add(exact.multiply(previous.get(large)));
        }
      }
    }
    return total;
  }
}

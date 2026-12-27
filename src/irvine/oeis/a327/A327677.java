package irvine.oeis.a327;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A327677 Number of colored compositions of n using all colors of an n-set such that any part i has a color pattern of i (distinct) colors in increasing order.
 * @author Gregory Morse
 */
public class A327677 extends Sequence0 {

  private final List<Z[]> mChoose = new ArrayList<>();
  private final List<Z[]> mRows = new ArrayList<>();
  private final List<List<Z>> mLog = new ArrayList<>();
  private int mN = -1;

  private Z[] choose(final int n) {
    while (mChoose.size() <= n) {
      final int k = mChoose.size();
      final Z[] row = new Z[k + 1];
      row[0] = Z.ONE;
      row[k] = Z.ONE;
      if (k > 0) {
        final Z[] old = mChoose.get(k - 1);
        for (int j = 1; j < k; ++j) {
          row[j] = old[j - 1].add(old[j]);
        }
      }
      mChoose.add(row);
    }
    return mChoose.get(n);
  }

  private Z logCoefficient(final int size, final int copies) {
    while (mLog.size() <= size) {
      mLog.add(new ArrayList<>(List.of(Z.ZERO)));
    }
    final List<Z> values = mLog.get(size);
    for (int r = values.size(); r <= copies; ++r) {
      final Z[] partLabels = choose(size * r);
      final Z[] partPositions = choose(r);
      Z v = Functions.FACTORIAL.z(r).multiply(r);
      // The logarithmic derivative of sum(z^r/(size*r)!), scaled
      // by r! and (size*r)! so its recurrence uses only integers.
      for (int s = 1; s < r; ++s) {
        v = v.subtract(values.get(s).multiply(partLabels[size * s]).multiply(partPositions[s])
          .multiply(Functions.FACTORIAL.z(r - s)));
      }
      values.add(v);
    }
    return values.get(copies);
  }

  private void extend(final int n) {
    final Z[] labels = choose(n);
    final Z[] row = new Z[n / 2 + 1];
    // Logarithmically differentiate the product over part sizes at
    // least two. Rows are scaled by n! and columns by the length factorial.
    for (int size = 2; size <= n; ++size) {
      for (int r = 1; r <= n / size; ++r) {
        final int w = n - size * r;
        final Z coef = labels[size * r].multiply(size).multiply(logCoefficient(size, r));
        final Z[] old = mRows.get(w);
        for (int l = 0; l < old.length; ++l) {
          if (old[l] != null) {
            final int k = l + r;
            final Z term = old[l].multiply(coef).multiply(choose(k)[r]);
            row[k] = row[k] == null ? term : row[k].add(term);
          }
        }
      }
    }
    for (int k = 1; k < row.length; ++k) {
      if (row[k] != null) {
        row[k] = row[k].divide(n);
      }
    }
    mRows.add(row);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      mRows.add(new Z[] {Z.ONE});
      return Z.ONE;
    }
    extend(mN);
    final Z[] labels = choose(mN);
    Z total = Z.ZERO;
    for (int w = 0; w <= mN; ++w) {
      final int singletons = mN - w;
      final Z[] row = mRows.get(w);
      final Z factor = labels[w];
      Z order = Functions.FACTORIAL.z(singletons);
      Z sum = Z.ZERO;
      for (int k = 0; k < row.length; ++k) {
        if (row[k] != null) {
          sum = sum.add(row[k].multiply(order));
        }
        order = order.multiply(singletons + k + 1L).divide(k + 1L);
      }
      total = total.add(factor.multiply(sum));
    }
    return total;
  }
}

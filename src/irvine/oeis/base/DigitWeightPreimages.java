package irvine.oeis.base;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntToLongFunction;

import irvine.math.z.Z;
import irvine.oeis.triangle.SortedRows;

/**
 * Rows of numbers with a given weighted digit sum, for increasing positive place weights.
 * @author Gregory Morse
 */
public class DigitWeightPreimages extends SortedRows {

  private final int mBase;
  private final IntToLongFunction mWeight;
  private final List<Long> mWeights = new ArrayList<>();

  /**
   * Construct the table starting at weight zero.
   * @param base digit base
   * @param weight place weights starting with the units position
   */
  protected DigitWeightPreimages(final int base, final IntToLongFunction weight) {
    super(0);
    mBase = base;
    mWeight = weight;
  }

  private void search(final List<Z> row, final long remaining, final int k, final Z prefix) {
    if (k < 0) {
      if (remaining == 0) {
        row.add(prefix);
      }
      return;
    }
    final long w = mWeights.get(k);
    final Z next = prefix.multiply(mBase);
    for (int d = 0; d < mBase && d * w <= remaining; ++d) {
      search(row, remaining - d * w, k - 1, next.add(d));
    }
  }

  @Override
  protected void row(final int n, final List<Z> row) {
    while (mWeights.isEmpty() || mWeights.get(mWeights.size() - 1) <= n) {
      mWeights.add(mWeight.applyAsLong(mWeights.size()));
    }
    int k = mWeights.size() - 1;
    while (k >= 0 && mWeights.get(k) > n) {
      --k;
    }
    search(row, n, k, Z.ZERO);
  }

  /**
   * Return the complete row for a specified weight.
   * @param n target weight
   * @return all representations, in increasing order
   */
  public List<Z> representations(final int n) {
    final List<Z> res = new ArrayList<>();
    row(n, res);
    return res;
  }
}

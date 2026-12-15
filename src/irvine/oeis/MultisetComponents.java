package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;

/**
 * Multisets by total size and number of components.
 * @author Gregory Morse
 */
public class MultisetComponents extends AbstractSequence {

  private final MemorySequence mTypes;
  private final List<List<Z>> mCounts = new ArrayList<>();
  private int mN;
  private int mK;

  /**
   * Construct the triangle.
   * @param offset initial row and column (0 or 1)
   * @param types numbers of component types starting at size 1
   */
  public MultisetComponents(final int offset, final Sequence types) {
    super(offset);
    mTypes = MemorySequence.cachedSequence(types);
    mN = offset;
    mK = offset;
  }

  /**
   * Count multisets of a given size and cardinality.
   * @param n total size
   * @param k number of components
   * @return count
   */
  public Z count(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    if (k == 1) {
      return mTypes.a(n - 1);
    }
    while (mCounts.size() <= k) {
      mCounts.add(new ArrayList<>());
    }
    final List<Z> col = mCounts.get(k);
    while (col.size() <= n - k) {
      // Logarithmic derivative in y of product (1 - y x^i)^(-types(i)).
      final int size = k + col.size();
      Z sum = Z.ZERO;
      for (int r = 1; r <= k; ++r) {
        for (int i = 1; r * (i - 1) <= size - k; ++i) {
          sum = sum.add(mTypes.a(i - 1).multiply(count(size - r * i, k - r)));
        }
      }
      col.add(sum.divide(k));
    }
    return col.get(n - k);
  }

  @Override
  public Z next() {
    final Z res = count(mN, mK);
    if (++mK > mN) {
      ++mN;
      mK = getOffset();
    }
    return res;
  }
}

package irvine.oeis.partition;

import irvine.math.MemoryFunctionInt3;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Partitions into products of pairs with both coordinates ordered.
 * @author Gregory Morse
 */
public class OrderedProductPartitions extends Sequence0 {

  /** Allowed relations between successive pairs. */
  protected enum Order {
    /** Both coordinates are nondecreasing. */
    WEAK,
    /** Both coordinates are nondecreasing, with at least one increasing. */
    DISTINCT,
    /** Both coordinates are increasing. */
    STRICT
  }

  private final int mMinimum;
  private final Order mOrder;
  private int mN = -1;
  private final MemoryFunctionInt3<Z> mCounts = new MemoryFunctionInt3<>() {
    @Override
    protected Z compute(final int n, final int a, final int b) {
      if (n == 0) {
        return Z.ONE;
      }
      final int step = mOrder == Order.STRICT ? 1 : 0;
      Z total = Z.ZERO;
      for (int i = Math.max(mMinimum, a + step); i <= n / i; ++i) {
        for (int j = Math.max(i, b + step); j <= n / i; ++j) {
          if (mOrder != Order.DISTINCT || i != a || j != b) {
            total = total.add(get(n - i * j, i, j));
          }
        }
      }
      return total;
    }
  };

  /**
   * Construct the sequence.
   * @param minimum smallest coordinate
   * @param order rule for consecutive pairs
   */
  protected OrderedProductPartitions(final int minimum, final Order order) {
    mMinimum = minimum;
    mOrder = order;
  }

  @Override
  public Z next() {
    return mCounts.get(++mN, mMinimum - 1, mMinimum - 1);
  }
}

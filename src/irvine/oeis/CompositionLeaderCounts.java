package irvine.oeis;

import java.util.function.BiPredicate;

import irvine.math.MemoryFunction3;
import irvine.math.z.Z;

/**
 * Count compositions subject to conditions on the first parts of maximal runs.
 * @author Gregory Morse
 */
public final class CompositionLeaderCounts extends MemoryFunction3<Z, Z> {

  private final BiPredicate<Integer, Integer> mContinue;
  private final BiPredicate<Integer, Integer> mOrder;
  private final boolean mDistinct;

  /**
   * Construct a counter with a comparison on successive leaders.
   * @param continuation test whether the next part continues the run
   * @param order test whether two successive leaders are allowed
   */
  public CompositionLeaderCounts(final BiPredicate<Integer, Integer> continuation, final BiPredicate<Integer, Integer> order) {
    mContinue = continuation;
    mOrder = order;
    mDistinct = false;
  }

  /**
   * Construct a counter for distinct leaders or a prescribed leader sum.
   * @param continuation test whether the next part continues the run
   * @param distinct true for distinct leaders, false for leader sums
   */
  public CompositionLeaderCounts(final BiPredicate<Integer, Integer> continuation, final boolean distinct) {
    mContinue = continuation;
    mOrder = null;
    mDistinct = distinct;
  }

  // State is the last leader, the set of leaders seen, or the outstanding sum.
  @Override
  protected Z compute(final Z remaining, final Z previous, final Z state) {
    final int n = remaining.intValueExact();
    final int last = previous.intValueExact();
    if (n == 0) {
      return mOrder != null || mDistinct || state.isZero() ? Z.ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      Z next = state;
      if (last == 0 || !mContinue.test(last, k)) {
        if (mOrder != null) {
          if (last != 0 && !mOrder.test(state.intValueExact(), k)) {
            continue;
          }
          next = Z.valueOf(k);
        } else if (mDistinct) {
          if (state.testBit(k)) {
            continue;
          }
          next = state.setBit(k);
        } else {
          next = state.subtract(k);
          if (next.signum() < 0) {
            continue;
          }
        }
      }
      // No future leader can exceed the sum of the remaining parts.
      if (mDistinct && next.bitLength() > n - k + 1) {
        next = next.and(Z.ONE.shiftLeft(n - k + 1).subtract(1));
      }
      sum = sum.add(get(Z.valueOf(n - k), Z.valueOf(k), next));
    }
    return sum;
  }

  /**
   * Count compositions with a given leader sum.
   * @param n total
   * @param k leader sum
   * @return count
   */
  public Z count(final int n, final int k) {
    return get(Z.valueOf(n), Z.ZERO, Z.valueOf(k));
  }

  /**
   * Count compositions with ordered or distinct leaders.
   * @param n total
   * @return count
   */
  public Z count(final long n) {
    return get(Z.valueOf(n), Z.ZERO, Z.ZERO);
  }

  /**
   * Count compositions failing the leader condition.
   * @param n total
   * @return count
   */
  public Z complement(final long n) {
    return (n == 0 ? Z.ONE : Z.ONE.shiftLeft(n - 1)).subtract(count(n));
  }
}

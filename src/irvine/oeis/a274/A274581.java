package irvine.oeis.a274;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A274581 Number T(n,k) of set partitions of [n] with alternating parity of elements and exactly k blocks; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A274581 extends Triangle {

  // Insert the elements in order, predicting the final parity of each block when opened.
  // Count blocks by whether they can receive the next element (opposite last parity)
  // and whether the current last parity matches the prediction. The fifth entry
  // says whether the next element may start a block after the last predicted end.
  private Map<List<Integer>, Z> mStates = Map.of(List.of(0, 0, 0, 0, 1), Z.ONE);
  private final int mLimit;

  /** Construct the sequence. */
  public A274581() {
    this(Integer.MAX_VALUE);
  }

  /**
   * Construct the triangle retaining only partitions with at most the given number of blocks.
   * @param limit maximum number of blocks
   */
  public A274581(final int limit) {
    mLimit = limit;
  }

  private void advance() {
    final Map<List<Integer>, Z> next = new HashMap<>();
    mStates.forEach((state, count) -> {
      final int a = state.get(0);
      final int b = state.get(1);
      final int c = state.get(2);
      final int d = state.get(3);
      final int open = state.get(4);
      // The next parity flips. Appending also flips the match for the chosen block.
      if (a > 0) {
        next.merge(List.of(c, d + 1, a - 1, b, 1 - open), count.multiply(a), Z::add);
      }
      if (b > 0) {
        next.merge(List.of(c + 1, d, a, b - 1, 1 - open), count.multiply(b), Z::add);
      }
      if (open == 1 && a + b + c + d < mLimit) {
        next.merge(List.of(c + 1, d, a, b, 1), count, Z::add);
        next.merge(List.of(c, d + 1, a, b, 0), count, Z::add);
      }
    });
    mStates = next;
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0 && n > 0) {
      advance();
    }
    // Only completed predictions count. The final block ends with the parity of n.
    Z sum = Z.ZERO;
    for (int j = 0; j <= k; ++j) {
      sum = sum.add(mStates.getOrDefault(List.of(j, 0, k - j, 0, 1), Z.ZERO));
    }
    return sum;
  }
}

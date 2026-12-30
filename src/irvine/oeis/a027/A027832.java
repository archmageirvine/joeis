package irvine.oeis.a027;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionSequence;

/**
 * A027832 Number of symmetric {-1, +1} matrices of order n with nonnegative row and column sums.
 * @author Gregory Morse
 */
public class A027832 extends MemoryFunctionSequence<List<Integer>, Z> {

  private int mN = 0;

  /** Construct the sequence. */
  public A027832() {
    super(1);
  }

  // Group the columns by how many more positive entries they require.
  private Z row(final List<Integer> need, final int i, final int remaining, final ArrayList<Integer> next) {
    final int n = need.size();
    if (remaining > n - i + 1) {
      return Z.ZERO;
    }
    if (i == n) {
      // The diagonal is free unless the row still needs a positive entry.
      final Z count = get(new ArrayList<>(next));
      return remaining > 0 ? count : count.multiply2();
    }
    final int d = need.get(i);
    int end = i + 1;
    while (end < n && need.get(end) == d) {
      ++end;
    }
    final int size = end - i;
    Z sum = Z.ZERO;
    for (int k = d == n ? size : 0; k <= size; ++k) {
      for (int j = 0; j < size; ++j) {
        next.add(j < size - k ? d : Math.max(0, d - 1));
      }
      sum = sum.add(Binomial.binomial(size, k).multiply(row(need, end, remaining - k, next)));
      next.subList(i - 1, end - 1).clear();
    }
    return sum;
  }

  @Override
  protected Z compute(final List<Integer> need) {
    final int n = need.size();
    if (n == 0 || need.get(0) == 0) {
      return Z.ONE.shiftLeft(n * (n + 1) / 2);
    }
    // Process the most constrained row first, keeping the residual demands in decreasing order.
    return row(need, 1, need.get(0), new ArrayList<>(n - 1));
  }

  @Override
  public Z next() {
    ++mN;
    return get(Collections.nCopies(mN, (mN + 1) / 2));
  }
}

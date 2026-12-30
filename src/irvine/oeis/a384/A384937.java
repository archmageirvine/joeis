package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunction2Sequence;

/**
 * A384937 Number for rooted ordered trees with edge weights summing to n, where edge weights are all greater than zero, and the sequences of edge weights in all downward paths are weakly increasing.
 * @author Gregory Morse
 */
public class A384937 extends MemoryFunction2Sequence<Integer, Z> {

  private final int mIncrement;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param increment minimum increase along a path
   */
  protected A384937(final int increment) {
    super(0);
    mIncrement = increment;
  }

  /** Construct the sequence. */
  public A384937() {
    this(0);
  }

  @Override
  protected Z compute(final Integer n, final Integer min) {
    if (n == 0) {
      return Z.ONE;
    }
    if (min > n) {
      return Z.ZERO;
    }
    // Split by the first edge weight.
    Z sum = Z.ZERO;
    for (int w = min; w <= n; ++w) {
      for (int i = 0; i <= n - w; ++i) {
        sum = sum.add(get(i, w + mIncrement).multiply(get(n - w - i, min)));
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    return get(++mN, 1);
  }
}

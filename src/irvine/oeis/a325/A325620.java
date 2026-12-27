package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt3Sequence;

/**
 * A325620 Number of integer partitions of n whose reciprocal factorial sum is an integer.
 * @author Gregory Morse
 */
public class A325620 extends MemoryFunctionInt3Sequence<Z> {

  private final boolean mUnit;
  private int mN;

  A325620(final boolean unit) {
    super(1);
    mUnit = unit;
  }

  /** Construct the sequence. */
  public A325620() {
    this(false);
  }

  // Split a part k into k+1 copies of k+1. Reversing from the largest
  // part is forced: its multiplicity must be divisible by that part.
  @Override
  protected Z compute(final int k, final int available, final int remaining) {
    final int cost = k * (k + 1) + 1;
    Z count = !mUnit || remaining == 0 ? Z.ONE : Z.ZERO;
    for (int j = 1; j <= Math.min(available, remaining / cost); ++j) {
      count = count.add(get(k + 1, (k + 1) * j, remaining - cost * j));
    }
    return count;
  }

  @Override
  public Z next() {
    ++mN;
    if (mUnit) {
      return get(1, 1, mN - 1);
    }
    // Each split one contributes weight four. Any surplus consists of ones.
    Z sum = Z.ONE;
    for (int j = 1; j <= mN / 4; ++j) {
      sum = sum.add(get(2, 2 * j, mN - 4 * j));
    }
    return sum;
  }
}

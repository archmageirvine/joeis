package irvine.oeis.a332;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A332765 Consider all permutations p_i of the first n primes; a(n) is the minimum over p_i of the maximal product of two adjacent primes in the permutation.
 * @author Gregory Morse
 */
public class A332765 extends AbstractSequence {

  private final boolean mCircular;
  private int mN = 1;

  /**
   * Construct the sequence.
   * @param circular include the pair across the ends
   */
  protected A332765(final boolean circular) {
    super(2);
    mCircular = circular;
  }

  /** Construct the sequence. */
  public A332765() {
    this(false);
  }

  @Override
  public Z next() {
    ++mN;
    // Alternate extremes, starting high for a path and low for a circle.
    // The tight pairs have index sum n+1 or n+2, respectively.
    final boolean wrap = mCircular && mN > 2;
    final int sum = mN + (wrap ? 2 : 1);
    Z max = Z.ZERO;
    for (int k = wrap ? 2 : 1; 2 * k < sum; ++k) {
      max = max.max(Functions.PRIME.z(k).multiply(Functions.PRIME.z(sum - k)));
    }
    return max;
  }
}

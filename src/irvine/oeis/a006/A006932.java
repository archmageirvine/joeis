package irvine.oeis.a006;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A006932 Number of permutations of [n] with at least one strong fixed point (a permutation p of {1,2,...,n} is said to have j as a strong fixed point if p(k) &lt; j for k &lt; j and p(k) &gt; j for k &gt; j).
 * @author Sean A. Irvine
 */
public class A006932 extends AbstractSequence {

  /**
   * Constructor with offset.
   * @param offset first index
   */
  protected A006932(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A006932() {
    super(1);
  }

  private final List<Z> mAvoid = new ArrayList<>(List.of(Z.ONE));
  protected Z mF = Z.ONE;

  @Override
  public Z next() {
    // Split at the first strong fixed point; the suffix is unrestricted.
    final int n = mAvoid.size();
    Z count = Z.ZERO;
    for (int k = 0; k < n; ++k) {
      count = count.multiply(n - k).add(mAvoid.get(k));
    }
    mF = mF.multiply(n);
    mAvoid.add(mF.subtract(count));
    return count;
  }
}

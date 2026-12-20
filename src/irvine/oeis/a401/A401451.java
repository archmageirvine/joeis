package irvine.oeis.a401;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A401451 Number of Young tableaux with walls of period n whose basic blocks are Z2, where Z2 is a special class of Young diagram with walls of shape 2 X 2.
 * @author Sean A. Irvine
 */
public class A401451 extends Sequence1 {

  // In y = 1 - x the integral from x to 1 shifts exponential coefficients.
  private Z[] mCoeffs;
  private final boolean mZ3;
  private boolean mFirst = true;

  protected A401451(final boolean z3) {
    mZ3 = z3;
    mCoeffs = z3 ? new Z[] {Z.ZERO, Z.ONE} : new Z[] {Z.ONE};
  }

  /** Construct the sequence. */
  public A401451() {
    this(false);
  }

  @Override
  public Z next() {
    if (mZ3 && mFirst) {
      mFirst = false;
      return Z.ONE;
    }
    final Z[] next = new Z[mCoeffs.length + 4];
    Arrays.fill(next, Z.ZERO);
    Z sum = Z.ZERO;
    for (int j = 0; j < mCoeffs.length; ++j) {
      // Evaluate at y = 1, scaled by the factorial of the final degree.
      // For Z3 finish with multiplication by y and one integration.
      final Z t = mCoeffs[j].multiply(j + 1);
      sum = mZ3 ? sum.multiply(j + 2).add(t) : sum.multiply(j).add(mCoeffs[j]);
      // Multiply by y - y^2/2 and integrate twice for the next block.
      next[j + 3] = next[j + 3].add(t);
      next[j + 4] = t.multiply(j + 2).divide2().negate();
    }
    final int degree = mCoeffs.length - 1;
    mCoeffs = next;
    return mZ3 ? sum.multiply(degree + 3) : sum;
  }
}

package irvine.oeis.a055;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A055419 Number of points in N^n of norm &lt;= 4.
 * @author Sean A. Irvine
 */
public class A055419 extends Sequence0 {

  private final Z[] mCounts;
  private final int mMultiplicity;

  /**
   * Count lattice points by squared norm.
   * @param term maximum squared norm
   * @param multiplicity number of signs for a nonzero coordinate
   */
  protected A055419(final int term, final int multiplicity) {
    mCounts = new Z[term + 1];
    Arrays.fill(mCounts, Z.ONE);
    mMultiplicity = multiplicity;
  }

  protected A055419(final int term) {
    this(term, 1);
  }

  /** Construct the sequence. */
  public A055419() {
    this(16);
  }

  @Override
  public Z next() {
    final Z result = mCounts[mCounts.length - 1];
    // Descend so each choice of the new coordinate uses the previous dimension.
    for (int j = mCounts.length - 1; j > 0; --j) {
      for (int k = 1; k * k <= j; ++k) {
        mCounts[j] = mCounts[j].add(mCounts[j - k * k].multiply(mMultiplicity));
      }
    }
    return result;
  }
}

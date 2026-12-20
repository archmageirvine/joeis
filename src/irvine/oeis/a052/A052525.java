package irvine.oeis.a052;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A052525 Number of unlabeled rooted trees with n leaves in which the degrees of the root and all internal nodes are &gt;= 3.
 * @author Sean A. Irvine
 */
public class A052525 extends EulerTransform {

  /** Construct the sequence. */
  public A052525() {
    super(0, 0);
  }

  @Override
  protected Z advance() {
    return mN == 1 ? Z.ONE : Z.ZERO;
  }

  @Override
  public Z next() {
    final Z total = super.next();
    if (mN <= 1) {
      return Z.ZERO;
    }
    // Remove multisets of size two. The singleton of weight n has
    // not yet been included in the Euler transform.
    Z pairs = (mN & 1) == 0 ? mAs.get(mN / 2) : Z.ZERO;
    for (int k = 1; k < mN; ++k) {
      pairs = pairs.add(mAs.get(k).multiply(mAs.get(mN - k)));
    }
    final Z t = total.subtract(pairs.divide2());
    mAs.set(mN, t);
    mCs.set(mN, mCs.get(mN).add(t.multiply(mN)));
    mBs.set(mN, total.add(t));
    return t;
  }
}

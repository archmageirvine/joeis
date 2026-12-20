package irvine.oeis.a052;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A052763 Number of rooted trees with n nodes and 4-colored non-root nodes.
 * @author Sean A. Irvine
 */
public class A052763 extends EulerTransform {

  /** Construct the sequence. */
  public A052763() {
    super(0);
    mPreTerms = new Z[] {Z.ZERO, Z.ONE};
  }

  @Override
  protected Z advance() {
    return mN == 1 ? Z.FOUR : mBs.get(mN - 1).multiply(4);
  }
}

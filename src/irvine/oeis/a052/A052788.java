package irvine.oeis.a052;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A052788 Number of rooted trees with n nodes and 5-colored non-root nodes.
 * @author Sean A. Irvine
 */
public class A052788 extends EulerTransform {

  /** Construct the sequence. */
  public A052788() {
    super(0, null, 0, 1);
  }

  @Override
  protected Z advance() {
    return mN == 1 ? Z.valueOf(5) : mBs.get(mN - 1).multiply(5);
  }
}

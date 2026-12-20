package irvine.oeis.a000;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A000151 Number of oriented rooted trees with n nodes. Also rooted trees with n nodes and 2-colored non-root nodes.
 * @author Sean A. Irvine
 */
public class A000151 extends EulerTransform {

  /** Construct the sequence. */
  public A000151() {
    super(1, 1);
  }

  protected Z rooted(final int n) {
    return n == 1 ? Z.ONE : mBs.get(n - 1);
  }

  @Override
  protected Z advance() {
    // Each branch at the root has two possible orientations.
    return rooted(mN).multiply2();
  }
}

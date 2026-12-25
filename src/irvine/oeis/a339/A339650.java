package irvine.oeis.a339;

import irvine.math.z.Z;
import irvine.oeis.tree.NamedLeafTreeCounts;
import irvine.oeis.tree.NamedLeafTreeCounts.Mode;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A339650 Triangle read by rows: T(n,k) is the number of trees with n leaves of exactly k colors and all non-leaf nodes having degree 3.
 * @author Gregory Morse
 */
public class A339650 extends BaseTriangle {
  private final NamedLeafTreeCounts mCounter = new NamedLeafTreeCounts(Mode.CUBIC);

  /** Construct the sequence. */
  public A339650() {
    super(0, 0, 0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCounter.exact(n, k);
  }
}

package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.tree.NamedLeafTreeCounts;
import irvine.oeis.tree.NamedLeafTreeCounts.Mode;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A319376 Triangle read by rows: T(n,k) is the number of lone-child-avoiding rooted trees with n leaves of exactly k colors.
 * @author Gregory Morse
 */
public class A319376 extends BaseTriangle {
  private final NamedLeafTreeCounts mCounter = new NamedLeafTreeCounts(Mode.ROOTED);

  /** Construct the sequence. */
  public A319376() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCounter.exact(n, k);
  }
}

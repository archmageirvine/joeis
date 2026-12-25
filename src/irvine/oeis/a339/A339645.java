package irvine.oeis.a339;

import irvine.math.z.Z;
import irvine.oeis.tree.LeafColoringOrbits;
import irvine.oeis.tree.LeafColoringOrbits.Mode;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A339645 Triangle read by rows: T(n,k) is the number of inequivalent colorings of lone-child-avoiding rooted trees with n colored leaves using exactly k colors.
 * @author Gregory Morse
 */
public class A339645 extends BaseTriangle {
  private final LeafColoringOrbits mCounter = new LeafColoringOrbits(Mode.LEAVES);

  /** Construct the sequence. */
  public A339645() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCounter.atMost(n, k).subtract(mCounter.atMost(n, k - 1));
  }
}

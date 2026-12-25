package irvine.oeis.a339;

import irvine.math.z.Z;
import irvine.oeis.tree.NamedLeafTreeCounts;
import irvine.oeis.tree.NamedLeafTreeCounts.Mode;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A339780 Triangle read by rows: T(n,k) is the number of homeomorphically irreducible leaf colored trees with n leaves using exactly k colors.
 * @author Gregory Morse
 */
public class A339780 extends BaseTriangle {
  private final NamedLeafTreeCounts mCounter = new NamedLeafTreeCounts(Mode.FREE);

  /** Construct the sequence. */
  public A339780() {
    super(0, 0, 0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCounter.exact(n, k);
  }
}

package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a318.A318869;
import irvine.oeis.a318.A318870;

/**
 * A005142 Number of connected bipartite graphs with n nodes.
 * @author Sean A. Irvine
 */
public class A005142 extends CachedSequence {

  private final DirectSequence mA = DirectSequence.create(0, new A318870());
  private final DirectSequence mB = DirectSequence.create(0, new A318869());

  /** Construct the sequence. */
  public A005142() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    } else if ((n & 1) == 1) {
      return mA.a(n).divide2();
    }
    final int k = n / 2;
    return a(k).add(mB.a(k)).add(mA.a(n)).subtract(mA.a(k)).divide2();
  }
}

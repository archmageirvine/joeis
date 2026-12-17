package irvine.oeis.a003;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A003661 Number of bipartite Steinhaus graphs on n nodes.
 * @author Sean A. Irvine
 */
public class A003661 extends CachedSequence {

  /** Construct the sequence. */
  public A003661() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ONE;
    } else if (n == 2) {
      return Z.TWO;
    } else if (n == 3) {
      return Z.FOUR;
    } else if ((n & 1) == 1) {
      return a(n / 2 + 1).multiply2().add(1);
    } else {
      return a(n / 2).add(a(n / 2 + 1));
    }
  }
}

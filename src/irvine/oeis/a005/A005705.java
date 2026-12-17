package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A005705 Number of partitions of 4*n into powers of 4.
 * @author Sean A. Irvine
 */
public class A005705 extends CachedSequence {

  /** Construct the sequence. */
  public A005705() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    return n == 0 ? Z.ONE : a(n - 1).add(a(n / 4));
  }

}

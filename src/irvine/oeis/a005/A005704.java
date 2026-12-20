package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A005704 Number of partitions of 3n into powers of 3.
 * @author Sean A. Irvine
 */
public class A005704 extends CachedSequence {

  /** Construct the sequence. */
  public A005704() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    return n == 0 ? Z.ONE : a(n - 1).add(a(n / 3));
  }

}

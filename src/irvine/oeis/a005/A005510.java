package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A005510 a(n) = 1 + a(floor(n/2))*a(ceiling(n/2)) for n &gt; 1, a(1) = 3.
 * @author Sean A. Irvine
 */
public class A005510 extends CachedSequence {

  protected Z start() {
    return Z.THREE;
  }

  /** Construct the sequence. */
  public A005510() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    return n == 1 ? start() : Z.ONE.add(a(n / 2).multiply(a((n + 1) / 2)));
  }
}

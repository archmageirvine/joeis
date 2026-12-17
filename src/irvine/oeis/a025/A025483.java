package irvine.oeis.a025;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A025483 a(0) = 0; a(n) = a(n/4)/4 if n = a(n/4) = 0 (mod 4); a(n) = a(n-1)+1 otherwise.
 * @author Sean A. Irvine
 */
public class A025483 extends CachedSequence {

  /** Construct the sequence. */
  public A025483() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    }
    if ((n & 3) == 0 && a(n / 4).mod(4) == 0) {
      return a(n / 4).divide(4);
    }
    return a(n - 1).add(1);
  }
}

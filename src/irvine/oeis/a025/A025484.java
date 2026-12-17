package irvine.oeis.a025;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A025484 a(0) = 0; a(n) = a(n/5)/5 if n = a(n/5) = 0 (mod 5); a(n) = a(n-1)+1 otherwise.
 * @author Sean A. Irvine
 */
public class A025484 extends CachedSequence {

  /** Construct the sequence. */
  public A025484() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    }
    if (n % 5 == 0 && a(n / 5).mod(5) == 0) {
      return a(n / 5).divide(5);
    }
    return a(n - 1).add(1);
  }
}

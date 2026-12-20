package irvine.oeis.a003;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A003000 Number of bifix-free (or primary, or unbordered) words of length n over a two-letter alphabet.
 * @author Sean A. Irvine
 */
public class A003000 extends CachedSequence {

  /** Construct the sequence. */
  public A003000() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    } else if ((n & 1) == 0) {
      return a(n - 1).multiply2().subtract(a(n / 2));
    } else {
      return a(n - 1).multiply2();
    }
  }
}

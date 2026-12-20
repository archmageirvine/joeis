package irvine.oeis.a019;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A019309 Number of "bifix-free" words of length n over a four-letter alphabet.
 * @author Sean A. Irvine
 */
public class A019309 extends CachedSequence {

  /** Construct the sequence. */
  public A019309() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    return a(n - 1).multiply(4).subtract((n & 1) == 0 ? a(n / 2) : Z.ZERO);
  }
}

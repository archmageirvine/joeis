package irvine.oeis.a045;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A045690 Number of binary words of length n (beginning with 0) whose autocorrelation function is the indicator of a singleton.
 * @author Sean A. Irvine
 */
public class A045690 extends CachedSequence {

  /** Construct the sequence. */
  public A045690() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    return n < 2 ? Z.ONE : a(n - 1).multiply2().subtract(a(n / 2).multiply(1 - (n & 1)));
  }
}

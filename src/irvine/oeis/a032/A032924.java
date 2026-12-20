package irvine.oeis.a032;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A032924 Numbers whose ternary expansion contains no 0.
 * @author Sean A. Irvine
 */
public class A032924 extends CachedSequence {

  /** Construct the sequence. */
  public A032924() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    }
    return (n & 1) == 0
      ? a(n / 2 - 1).multiply(3).add(2)
      : a((n - 1) / 2).multiply(3).add(1);
  }
}

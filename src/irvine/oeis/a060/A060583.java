package irvine.oeis.a060;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A060583 A ternary code related to the Tower of Hanoi.
 * @author Sean A. Irvine
 */
public class A060583 extends CachedSequence {

  /** Construct the sequence. */
  public A060583() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    }
    return a(n / 3).multiply(3).add((6 - n % 3 - a(n / 3).intValue() % 3) % 3);
  }
}

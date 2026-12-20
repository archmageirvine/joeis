package irvine.oeis.a006;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A006288 Loxton-van der Poorten sequence: base-4 representation contains only -1, 0, +1.
 * @author Sean A. Irvine
 */
public class A006288 extends CachedSequence {

  /** Construct the sequence. */
  public A006288() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    return n < 2 ? Z.valueOf(n) : a((n + 1) / 3).shiftLeft(2).add((n + 1) % 3 - 1);
  }
}

package irvine.oeis.a006;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A006159 a(n) = a(a(n-4)) + a(n-a(n-4)).
 * @author Sean A. Irvine
 */
public class A006159 extends CachedSequence {

  /** Construct the sequence. */
  public A006159() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    return n < 5 ? Z.ONE : a(a(n - 4).intValueExact()).add(a(n - a(n - 4).intValueExact()));
  }

}

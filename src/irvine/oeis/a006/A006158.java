package irvine.oeis.a006;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A006158 a(n) = a(a(n-3)) + a(n-a(n-3)).
 * @author Sean A. Irvine
 */
public class A006158 extends CachedSequence {

  /** Construct the sequence. */
  public A006158() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    return n < 4 ? Z.ONE : a(a(n - 3).intValueExact()).add(a(n - a(n - 3).intValueExact()));
  }

}

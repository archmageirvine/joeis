package irvine.oeis.a006;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A006160 a(n)=a(a(n-5))+a(n-a(n-5)).
 * @author Sean A. Irvine
 */
public class A006160 extends CachedSequence {

  /** Construct the sequence. */
  public A006160() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    return n < 6 ? Z.ONE : a(a(n - 5).intValueExact()).add(a(n - a(n - 5).intValueExact()));
  }

}

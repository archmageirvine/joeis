package irvine.oeis.a006;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A006336 a(n) = a(n-1) + a(n - 1 - number of even terms so far).
 * @author Sean A. Irvine
 */
public class A006336 extends CachedSequence {

  /** Construct the sequence. */
  public A006336() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    return n == 1 ? Z.ONE : a(n - 1).add(a(CR.valueOf(n).divide(CR.PHI).floor()));
  }
}

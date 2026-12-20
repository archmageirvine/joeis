package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.gf.GfSequence;

/**
 * A058585 An approximation to A000084(n).
 * @author Sean A. Irvine
 */
public class A058585 extends GfSequence {

  /** Construct the sequence. */
  public A058585() {
    super(0, "(5-3*x-2*x^2-3*sqrt(1+(-30*x-11*x^2+12*x^3+4*x^4)/9))/2");
  }

  @Override
  public Z a(final long n) {
    return q(n).floor();
  }
}

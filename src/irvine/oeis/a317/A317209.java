package irvine.oeis.a317;

import irvine.math.z.Z;
import irvine.oeis.gf.EgfSequence;

/**
 * A317209 Coefficients arising from the Taylor series expansion of log(arcsin(x)/log(1+x)).
 * @author Sean A. Irvine
 */
public class A317209 extends EgfSequence {

  /** Construct the sequence. */
  public A317209() {
    super(1, "log(asin(x)/log(1+x))");
  }

  @Override
  public Z a(final long n) {
    // The definition calls for truncation toward zero.
    return q(n).toZ();
  }
}

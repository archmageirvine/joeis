package irvine.oeis.a002;

import irvine.math.z.Z;
import irvine.oeis.gf.GfSequence;

/**
 * A002549 Numerators of coefficients of log(1+x)/sqrt(1+x).
 * @author Sean A. Irvine
 */
public class A002549 extends GfSequence {

  /** Construct the sequence. */
  public A002549() {
    super(1, "log(1+x)/sqrt(1+x)");
  }

  @Override
  public Z a(final long n) {
    return super.a(n).abs();
  }
}

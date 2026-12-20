package irvine.oeis.a075;

import irvine.math.z.Z;
import irvine.oeis.gf.EgfSequence;

/**
 * A075178 Denominators of expansion of 1/x+1/log(1-x).
 * @author Sean A. Irvine
 */
public class A075178 extends EgfSequence {

  /** Construct the sequence. */
  public A075178() {
    super(0, "(1+x/log(1-x))/x");
  }

  @Override
  public Z a(final long n) {
    return q(n).den();
  }
}
